import { WebsiteLayout } from "presentation/layouts/WebsiteLayout";
import { Fragment, memo, useCallback, useEffect, useState } from "react";
import { Seo } from "@presentation/components/ui/Seo";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useIntl } from "react-intl";
import { api } from "@infrastructure/apis/api";
import { UserProfile } from "@infrastructure/apis/types";
import { Button, Stack, TextField, Typography } from "@mui/material";
import { toast } from "react-toastify";

export const ProfilePage = memo(() => {
    const { formatMessage } = useIntl();
    const [profile, setProfile] = useState<UserProfile | null>(null);
    const [bio, setBio] = useState("");
    const [university, setUniversity] = useState("");
    const [year, setYear] = useState("");
    const [editing, setEditing] = useState(false);

    const fetchProfile = useCallback(async () => {
        try {
            const data = await api.get<UserProfile>("/api/profile");
            setProfile(data);
            setBio(data.bio || "");
            setUniversity(data.university || "");
            setYear(data.year?.toString() || "");
        } catch {
            toast.error("Failed to load profile");
        }
    }, []);

    useEffect(() => { fetchProfile(); }, [fetchProfile]);

    const handleSave = async () => {
        try {
            await api.put("/api/profile", {
                bio: bio || undefined,
                university: university || undefined,
                year: year ? parseInt(year) : undefined,
            });
            toast.success("Profile updated");
            setEditing(false);
            fetchProfile();
        } catch {
            toast.error("Failed to update profile");
        }
    };

    if (!profile) return null;

    return (
        <Fragment>
            <Seo title="StudyHub | Profile" />
            <WebsiteLayout>
                <div className="px-[50px] flex justify-center">
                    <div className="w-full max-w-[600px]">
                        <ContentCard title={formatMessage({ id: "globals.profile" })}>
                            <Stack spacing={3}>
                                <div>
                                    <Typography variant="subtitle2" color="textSecondary">{formatMessage({ id: "globals.username" })}</Typography>
                                    <Typography variant="body1">{profile.username}</Typography>
                                </div>
                                <div>
                                    <Typography variant="subtitle2" color="textSecondary">{formatMessage({ id: "globals.email" })}</Typography>
                                    <Typography variant="body1">{profile.email}</Typography>
                                </div>

                                {editing ? (
                                    <>
                                        <TextField label={formatMessage({ id: "globals.bio" })} value={bio} onChange={(e) => setBio(e.target.value)} multiline rows={3} fullWidth />
                                        <TextField label={formatMessage({ id: "globals.university" })} value={university} onChange={(e) => setUniversity(e.target.value)} fullWidth />
                                        <TextField label={formatMessage({ id: "globals.year" })} value={year} onChange={(e) => setYear(e.target.value)} type="number" fullWidth />
                                        <div className="flex gap-2">
                                            <Button variant="contained" onClick={handleSave}>{formatMessage({ id: "globals.save" })}</Button>
                                            <Button variant="outlined" onClick={() => setEditing(false)}>{formatMessage({ id: "globals.cancel" })}</Button>
                                        </div>
                                    </>
                                ) : (
                                    <>
                                        <div>
                                            <Typography variant="subtitle2" color="textSecondary">{formatMessage({ id: "globals.bio" })}</Typography>
                                            <Typography variant="body1">{profile.bio || "-"}</Typography>
                                        </div>
                                        <div>
                                            <Typography variant="subtitle2" color="textSecondary">{formatMessage({ id: "globals.university" })}</Typography>
                                            <Typography variant="body1">{profile.university || "-"}</Typography>
                                        </div>
                                        <div>
                                            <Typography variant="subtitle2" color="textSecondary">{formatMessage({ id: "globals.year" })}</Typography>
                                            <Typography variant="body1">{profile.year || "-"}</Typography>
                                        </div>
                                        <Button variant="outlined" onClick={() => setEditing(true)}>{formatMessage({ id: "globals.edit" })} {formatMessage({ id: "globals.profile" })}</Button>
                                    </>
                                )}
                            </Stack>
                        </ContentCard>
                    </div>
                </div>
            </WebsiteLayout>
        </Fragment>
    );
});
