import { WebsiteLayout } from "presentation/layouts/WebsiteLayout";
import { Fragment, memo, useCallback, useEffect, useState } from "react";
import { Seo } from "@presentation/components/ui/Seo";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useIntl } from "react-intl";
import { api } from "@infrastructure/apis/api";
import { Task, Subject, PagedResponse, CreateTaskRequest, UpdateTaskRequest } from "@infrastructure/apis/types";
import {
    Button, Chip, Dialog, DialogActions, DialogContent, DialogContentText, DialogTitle,
    FormControl, IconButton, InputLabel, MenuItem, Pagination, Select, Table, TableBody,
    TableCell, TableContainer, TableHead, TableRow, Paper, TextField, Stack, Checkbox, FormControlLabel
} from "@mui/material";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import AddIcon from "@mui/icons-material/Add";
import CheckCircleIcon from "@mui/icons-material/CheckCircle";
import RadioButtonUncheckedIcon from "@mui/icons-material/RadioButtonUnchecked";
import { toast } from "react-toastify";

export const TasksPage = memo(() => {
    const { formatMessage } = useIntl();
    const [tasks, setTasks] = useState<Task[]>([]);
    const [subjects, setSubjects] = useState<Subject[]>([]);
    const [page, setPage] = useState(0);
    const [totalPages, setTotalPages] = useState(0);
    const [search, setSearch] = useState("");
    const [searchInput, setSearchInput] = useState("");

    // Form dialog
    const [formOpen, setFormOpen] = useState(false);
    const [editingTask, setEditingTask] = useState<Task | null>(null);
    const [formTitle, setFormTitle] = useState("");
    const [formDescription, setFormDescription] = useState("");
    const [formDeadline, setFormDeadline] = useState("");
    const [formPriority, setFormPriority] = useState("0");
    const [formSubjectId, setFormSubjectId] = useState("");
    const [formTags, setFormTags] = useState("");

    // Delete dialog
    const [deleteOpen, setDeleteOpen] = useState(false);
    const [deletingTask, setDeletingTask] = useState<Task | null>(null);

    const fetchTasks = useCallback(async () => {
        try {
            const searchParam = search ? `&search=${encodeURIComponent(search)}` : "";
            const data = await api.get<PagedResponse<Task>>(`/api/tasks?page=${page}&size=10${searchParam}`);
            setTasks(data.content);
            setTotalPages(data.totalPages);
        } catch {
            toast.error("Failed to load tasks");
        }
    }, [page, search]);

    const fetchSubjects = useCallback(async () => {
        try {
            const data = await api.get<PagedResponse<Subject>>("/api/subjects?page=0&size=100");
            setSubjects(data.content);
        } catch { /* ignore */ }
    }, []);

    useEffect(() => { fetchTasks(); }, [fetchTasks]);
    useEffect(() => { fetchSubjects(); }, [fetchSubjects]);

    const handleSearch = () => { setSearch(searchInput); setPage(0); };

    const openAddDialog = () => {
        setEditingTask(null);
        setFormTitle(""); setFormDescription(""); setFormDeadline("");
        setFormPriority("0"); setFormSubjectId(subjects[0]?.id || ""); setFormTags("");
        setFormOpen(true);
    };

    const openEditDialog = (task: Task) => {
        setEditingTask(task);
        setFormTitle(task.title);
        setFormDescription(task.description || "");
        setFormDeadline(task.deadline ? task.deadline.substring(0, 16) : "");
        setFormPriority(task.priority.toString());
        setFormSubjectId(task.subjectId);
        setFormTags(task.tags.map(t => t.name).join(", "));
        setFormOpen(true);
    };

    const handleSave = async () => {
        try {
            const tagNames = formTags.split(",").map(t => t.trim()).filter(t => t.length > 0);
            if (editingTask) {
                const body: UpdateTaskRequest = {
                    title: formTitle,
                    description: formDescription || undefined,
                    deadline: formDeadline || undefined,
                    priority: parseInt(formPriority),
                    tagNames,
                };
                await api.put(`/api/tasks/${editingTask.id}`, body);
                toast.success("Task updated");
            } else {
                const body: CreateTaskRequest = {
                    title: formTitle,
                    description: formDescription || undefined,
                    deadline: formDeadline || undefined,
                    priority: parseInt(formPriority),
                    subjectId: formSubjectId,
                    tagNames,
                };
                await api.post("/api/tasks", body);
                toast.success("Task created");
            }
            setFormOpen(false);
            fetchTasks();
        } catch {
            toast.error("Failed to save task");
        }
    };

    const toggleComplete = async (task: Task) => {
        try {
            await api.put(`/api/tasks/${task.id}`, { completed: !task.completed });
            toast.success(task.completed ? "Task marked as pending" : "Task completed!");
            fetchTasks();
        } catch {
            toast.error("Failed to update task");
        }
    };

    const openDeleteDialog = (task: Task) => { setDeletingTask(task); setDeleteOpen(true); };

    const handleDelete = async () => {
        if (!deletingTask) return;
        try {
            await api.delete(`/api/tasks/${deletingTask.id}`);
            toast.success("Task deleted");
            setDeleteOpen(false);
            fetchTasks();
        } catch {
            toast.error("Failed to delete task");
        }
    };

    const priorityLabel = (p: number) => {
        if (p >= 3) return "High";
        if (p >= 1) return "Medium";
        return "Low";
    };

    return (
        <Fragment>
            <Seo title="StudyHub | Tasks" />
            <WebsiteLayout>
                <div className="px-[50px]">
                    <ContentCard title={formatMessage({ id: "globals.tasks" })}>
                        <div className="flex gap-4 mb-4 items-center">
                            <TextField size="small" placeholder={formatMessage({ id: "globals.search" })}
                                       value={searchInput} onChange={(e) => setSearchInput(e.target.value)}
                                       onKeyDown={(e) => e.key === "Enter" && handleSearch()} />
                            <Button variant="outlined" onClick={handleSearch}>{formatMessage({ id: "globals.search" })}</Button>
                            <div className="ml-auto">
                                <Button variant="contained" startIcon={<AddIcon />} onClick={openAddDialog}>
                                    {formatMessage({ id: "globals.add" })}
                                </Button>
                            </div>
                        </div>

                        <TableContainer component={Paper}>
                            <Table>
                                <TableHead>
                                    <TableRow>
                                        <TableCell>{formatMessage({ id: "globals.status" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.title" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.subject" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.priority" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.deadline" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.tags" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.actions" })}</TableCell>
                                    </TableRow>
                                </TableHead>
                                <TableBody>
                                    {tasks.map((t) => (
                                        <TableRow key={t.id} sx={{ opacity: t.completed ? 0.6 : 1 }}>
                                            <TableCell>
                                                <IconButton onClick={() => toggleComplete(t)}>
                                                    {t.completed ? <CheckCircleIcon color="success" /> : <RadioButtonUncheckedIcon />}
                                                </IconButton>
                                            </TableCell>
                                            <TableCell sx={{ textDecoration: t.completed ? "line-through" : "none" }}>{t.title}</TableCell>
                                            <TableCell>{t.subjectName}</TableCell>
                                            <TableCell>{priorityLabel(t.priority)}</TableCell>
                                            <TableCell>{t.deadline ? new Date(t.deadline).toLocaleDateString() : "-"}</TableCell>
                                            <TableCell>
                                                <div className="flex gap-1 flex-wrap">
                                                    {t.tags.map(tag => <Chip key={tag.id} label={tag.name} size="small" />)}
                                                </div>
                                            </TableCell>
                                            <TableCell>
                                                <IconButton onClick={() => openEditDialog(t)}><EditIcon /></IconButton>
                                                <IconButton onClick={() => openDeleteDialog(t)}><DeleteIcon color="error" /></IconButton>
                                            </TableCell>
                                        </TableRow>
                                    ))}
                                    {tasks.length === 0 && (
                                        <TableRow><TableCell colSpan={7} align="center">{formatMessage({ id: "globals.noData" })}</TableCell></TableRow>
                                    )}
                                </TableBody>
                            </Table>
                        </TableContainer>

                        {totalPages > 1 && (
                            <div className="flex justify-center mt-4">
                                <Pagination count={totalPages} page={page + 1} onChange={(_, v) => setPage(v - 1)} />
                            </div>
                        )}
                    </ContentCard>
                </div>

                {/* Add/Edit Dialog */}
                <Dialog open={formOpen} onClose={() => setFormOpen(false)} maxWidth="sm" fullWidth>
                    <DialogTitle>{editingTask ? formatMessage({ id: "globals.edit" }) : formatMessage({ id: "globals.add" })} Task</DialogTitle>
                    <DialogContent>
                        <Stack spacing={2} sx={{ mt: 1 }}>
                            <TextField label={formatMessage({ id: "globals.title" })} value={formTitle} onChange={(e) => setFormTitle(e.target.value)} fullWidth required />
                            <TextField label={formatMessage({ id: "globals.description" })} value={formDescription} onChange={(e) => setFormDescription(e.target.value)} fullWidth multiline rows={3} />
                            {!editingTask && (
                                <FormControl fullWidth>
                                    <InputLabel>{formatMessage({ id: "globals.subject" })}</InputLabel>
                                    <Select value={formSubjectId} onChange={(e) => setFormSubjectId(e.target.value)} label={formatMessage({ id: "globals.subject" })}>
                                        {subjects.map(s => <MenuItem key={s.id} value={s.id}>{s.name}</MenuItem>)}
                                    </Select>
                                </FormControl>
                            )}
                            <TextField label={formatMessage({ id: "globals.priority" })} value={formPriority} onChange={(e) => setFormPriority(e.target.value)} type="number" fullWidth />
                            <TextField label={formatMessage({ id: "globals.deadline" })} value={formDeadline} onChange={(e) => setFormDeadline(e.target.value)} type="datetime-local" fullWidth InputLabelProps={{ shrink: true }} />
                            <TextField label={formatMessage({ id: "globals.tags" }) + " (comma separated)"} value={formTags} onChange={(e) => setFormTags(e.target.value)} fullWidth />
                        </Stack>
                    </DialogContent>
                    <DialogActions>
                        <Button onClick={() => setFormOpen(false)}>{formatMessage({ id: "globals.cancel" })}</Button>
                        <Button onClick={handleSave} variant="contained" disabled={!formTitle || (!editingTask && !formSubjectId)}>{formatMessage({ id: "globals.save" })}</Button>
                    </DialogActions>
                </Dialog>

                {/* Delete Confirmation Dialog */}
                <Dialog open={deleteOpen} onClose={() => setDeleteOpen(false)}>
                    <DialogTitle>{formatMessage({ id: "globals.confirmDeleteTitle" })}</DialogTitle>
                    <DialogContent><DialogContentText>{formatMessage({ id: "globals.confirmDelete" })}</DialogContentText></DialogContent>
                    <DialogActions>
                        <Button onClick={() => setDeleteOpen(false)}>{formatMessage({ id: "globals.cancel" })}</Button>
                        <Button onClick={handleDelete} color="error" variant="contained">{formatMessage({ id: "globals.delete" })}</Button>
                    </DialogActions>
                </Dialog>
            </WebsiteLayout>
        </Fragment>
    );
});
