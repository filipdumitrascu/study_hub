import { WebsiteLayout } from "presentation/layouts/WebsiteLayout";
import { Fragment, memo, useCallback, useState } from "react";
import { Seo } from "@presentation/components/ui/Seo";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useIntl } from "react-intl";
import { api } from "@infrastructure/apis/api";
import { CreateFeedbackRequest } from "@infrastructure/apis/types";
import {
    Button, Checkbox, FormControl, FormControlLabel, FormLabel,
    MenuItem, Radio, RadioGroup, Select, Stack, TextField, InputLabel, Typography
} from "@mui/material";
import { toast } from "react-toastify";

export const FeedbackPage = memo(() => {
    const { formatMessage } = useIntl();
    const [rating, setRating] = useState<number>(5);
    const [category, setCategory] = useState<string>("General");
    const [anonymous, setAnonymous] = useState(false);
    const [message, setMessage] = useState("");
    const [isSubmitting, setIsSubmitting] = useState(false);
    const [submitted, setSubmitted] = useState(false);

    const handleSubmit = useCallback(async () => {
        setIsSubmitting(true);
        try {
            const body: CreateFeedbackRequest = {
                rating,
                category,
                anonymous,
                message: message || undefined,
            };
            await api.post("/api/feedback", body);
            toast.success("Feedback submitted! Thank you!");
            setSubmitted(true);
        } catch {
            toast.error("Failed to submit feedback");
        } finally {
            setIsSubmitting(false);
        }
    }, [rating, category, anonymous, message]);

    const resetForm = () => {
        setRating(5);
        setCategory("General");
        setAnonymous(false);
        setMessage("");
        setSubmitted(false);
    };

    return (
        <Fragment>
            <Seo title="StudyHub | Feedback" />
            <WebsiteLayout>
                <div className="px-[50px] flex justify-center">
                    <div className="w-full max-w-[600px]">
                        <ContentCard title={formatMessage({ id: "globals.feedback" })}>
                            {submitted ? (
                                <div className="text-center py-8">
                                    <Typography variant="h6" gutterBottom>Thank you for your feedback!</Typography>
                                    <Typography color="textSecondary" paragraph>Your response has been recorded.</Typography>
                                    <Button variant="contained" onClick={resetForm}>Submit Another</Button>
                                </div>
                            ) : (
                                <Stack spacing={3}>
                                    {/* SELECT - rating */}
                                    <FormControl fullWidth>
                                        <InputLabel>{formatMessage({ id: "globals.rating" })}</InputLabel>
                                        <Select value={rating} onChange={(e) => setRating(e.target.value as number)} label={formatMessage({ id: "globals.rating" })}>
                                            <MenuItem value={1}>1 - Very Poor</MenuItem>
                                            <MenuItem value={2}>2 - Poor</MenuItem>
                                            <MenuItem value={3}>3 - Average</MenuItem>
                                            <MenuItem value={4}>4 - Good</MenuItem>
                                            <MenuItem value={5}>5 - Excellent</MenuItem>
                                        </Select>
                                    </FormControl>

                                    {/* RADIO - category */}
                                    <FormControl>
                                        <FormLabel>{formatMessage({ id: "globals.category" })}</FormLabel>
                                        <RadioGroup row value={category} onChange={(e) => setCategory(e.target.value)}>
                                            <FormControlLabel value="General" control={<Radio />} label="General" />
                                            <FormControlLabel value="UI" control={<Radio />} label="UI/Design" />
                                            <FormControlLabel value="Feature" control={<Radio />} label="Feature Request" />
                                            <FormControlLabel value="Bug" control={<Radio />} label="Bug Report" />
                                        </RadioGroup>
                                    </FormControl>

                                    {/* CHECKBOX - anonymous */}
                                    <FormControlLabel
                                        control={<Checkbox checked={anonymous} onChange={(e) => setAnonymous(e.target.checked)} />}
                                        label={formatMessage({ id: "globals.anonymous" }) + " - Submit without showing your name"}
                                    />

                                    {/* TEXT - message */}
                                    <TextField
                                        label={formatMessage({ id: "globals.message" })}
                                        value={message}
                                        onChange={(e) => setMessage(e.target.value)}
                                        multiline
                                        rows={4}
                                        fullWidth
                                        placeholder="Tell us what you think about StudyHub..."
                                    />

                                    <Button
                                        variant="contained"
                                        onClick={handleSubmit}
                                        disabled={isSubmitting}
                                        size="large"
                                    >
                                        {isSubmitting ? "Submitting..." : formatMessage({ id: "globals.submit" })}
                                    </Button>
                                </Stack>
                            )}
                        </ContentCard>
                    </div>
                </div>
            </WebsiteLayout>
        </Fragment>
    );
});
