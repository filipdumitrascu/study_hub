import { WebsiteLayout } from "presentation/layouts/WebsiteLayout";
import { Fragment, memo, useCallback, useEffect, useState } from "react";
import { Seo } from "@presentation/components/ui/Seo";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useIntl } from "react-intl";
import { api } from "@infrastructure/apis/api";
import { Subject, PagedResponse, CreateSubjectRequest, UpdateSubjectRequest } from "@infrastructure/apis/types";
import {
    Button, Dialog, DialogActions, DialogContent, DialogContentText, DialogTitle,
    IconButton, Pagination, Table, TableBody, TableCell, TableContainer,
    TableHead, TableRow, Paper, TextField, Stack
} from "@mui/material";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import AddIcon from "@mui/icons-material/Add";
import { toast } from "react-toastify";

export const SubjectsPage = memo(() => {
    const { formatMessage } = useIntl();
    const [subjects, setSubjects] = useState<Subject[]>([]);
    const [page, setPage] = useState(0);
    const [totalPages, setTotalPages] = useState(0);
    const [search, setSearch] = useState("");
    const [searchInput, setSearchInput] = useState("");

    // Add/Edit dialog
    const [formOpen, setFormOpen] = useState(false);
    const [editingSubject, setEditingSubject] = useState<Subject | null>(null);
    const [formName, setFormName] = useState("");
    const [formDescription, setFormDescription] = useState("");
    const [formSemester, setFormSemester] = useState("");

    // Delete dialog
    const [deleteOpen, setDeleteOpen] = useState(false);
    const [deletingSubject, setDeletingSubject] = useState<Subject | null>(null);

    const fetchSubjects = useCallback(async () => {
        try {
            const searchParam = search ? `&search=${encodeURIComponent(search)}` : "";
            const data = await api.get<PagedResponse<Subject>>(
                `/api/subjects?page=${page}&size=10${searchParam}`
            );
            setSubjects(data.content);
            setTotalPages(data.totalPages);
        } catch {
            toast.error("Failed to load subjects");
        }
    }, [page, search]);

    useEffect(() => { fetchSubjects(); }, [fetchSubjects]);

    const handleSearch = () => { setSearch(searchInput); setPage(0); };

    const openAddDialog = () => {
        setEditingSubject(null);
        setFormName(""); setFormDescription(""); setFormSemester("");
        setFormOpen(true);
    };

    const openEditDialog = (subject: Subject) => {
        setEditingSubject(subject);
        setFormName(subject.name);
        setFormDescription(subject.description || "");
        setFormSemester(subject.semester?.toString() || "");
        setFormOpen(true);
    };

    const handleSave = async () => {
        try {
            if (editingSubject) {
                const body: UpdateSubjectRequest = {
                    name: formName,
                    description: formDescription || undefined,
                    semester: formSemester ? parseInt(formSemester) : undefined,
                };
                await api.put(`/api/subjects/${editingSubject.id}`, body);
                toast.success("Subject updated");
            } else {
                const body: CreateSubjectRequest = {
                    name: formName,
                    description: formDescription || undefined,
                    semester: formSemester ? parseInt(formSemester) : undefined,
                };
                await api.post("/api/subjects", body);
                toast.success("Subject created");
            }
            setFormOpen(false);
            fetchSubjects();
        } catch {
            toast.error("Failed to save subject");
        }
    };

    const openDeleteDialog = (subject: Subject) => {
        setDeletingSubject(subject);
        setDeleteOpen(true);
    };

    const handleDelete = async () => {
        if (!deletingSubject) return;
        try {
            await api.delete(`/api/subjects/${deletingSubject.id}`);
            toast.success("Subject deleted");
            setDeleteOpen(false);
            fetchSubjects();
        } catch {
            toast.error("Failed to delete subject");
        }
    };

    return (
        <Fragment>
            <Seo title="StudyHub | Subjects" />
            <WebsiteLayout>
                <div className="px-[50px]">
                    <ContentCard title={formatMessage({ id: "globals.subjects" })}>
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
                                        <TableCell>{formatMessage({ id: "globals.name" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.description" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.semester" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.taskCount" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.createdAt" })}</TableCell>
                                        <TableCell>{formatMessage({ id: "globals.actions" })}</TableCell>
                                    </TableRow>
                                </TableHead>
                                <TableBody>
                                    {subjects.map((s) => (
                                        <TableRow key={s.id}>
                                            <TableCell>{s.name}</TableCell>
                                            <TableCell>{s.description || "-"}</TableCell>
                                            <TableCell>{s.semester || "-"}</TableCell>
                                            <TableCell>{s.taskCount}</TableCell>
                                            <TableCell>{new Date(s.createdAt).toLocaleDateString()}</TableCell>
                                            <TableCell>
                                                <IconButton onClick={() => openEditDialog(s)}><EditIcon /></IconButton>
                                                <IconButton onClick={() => openDeleteDialog(s)}><DeleteIcon color="error" /></IconButton>
                                            </TableCell>
                                        </TableRow>
                                    ))}
                                    {subjects.length === 0 && (
                                        <TableRow><TableCell colSpan={6} align="center">{formatMessage({ id: "globals.noData" })}</TableCell></TableRow>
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
                    <DialogTitle>{editingSubject ? formatMessage({ id: "globals.edit" }) : formatMessage({ id: "globals.add" })} {formatMessage({ id: "globals.subject" })}</DialogTitle>
                    <DialogContent>
                        <Stack spacing={2} sx={{ mt: 1 }}>
                            <TextField label={formatMessage({ id: "globals.name" })} value={formName} onChange={(e) => setFormName(e.target.value)} fullWidth required />
                            <TextField label={formatMessage({ id: "globals.description" })} value={formDescription} onChange={(e) => setFormDescription(e.target.value)} fullWidth multiline rows={3} />
                            <TextField label={formatMessage({ id: "globals.semester" })} value={formSemester} onChange={(e) => setFormSemester(e.target.value)} type="number" fullWidth />
                        </Stack>
                    </DialogContent>
                    <DialogActions>
                        <Button onClick={() => setFormOpen(false)}>{formatMessage({ id: "globals.cancel" })}</Button>
                        <Button onClick={handleSave} variant="contained" disabled={!formName}>{formatMessage({ id: "globals.save" })}</Button>
                    </DialogActions>
                </Dialog>

                {/* Delete Confirmation Dialog */}
                <Dialog open={deleteOpen} onClose={() => setDeleteOpen(false)}>
                    <DialogTitle>{formatMessage({ id: "globals.confirmDeleteTitle" })}</DialogTitle>
                    <DialogContent>
                        <DialogContentText>{formatMessage({ id: "globals.confirmDelete" })}</DialogContentText>
                    </DialogContent>
                    <DialogActions>
                        <Button onClick={() => setDeleteOpen(false)}>{formatMessage({ id: "globals.cancel" })}</Button>
                        <Button onClick={handleDelete} color="error" variant="contained">{formatMessage({ id: "globals.delete" })}</Button>
                    </DialogActions>
                </Dialog>
            </WebsiteLayout>
        </Fragment>
    );
});
