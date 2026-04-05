import { Button, CircularProgress, FormControl, FormHelperText, FormLabel, Stack, OutlinedInput } from "@mui/material";
import { FormattedMessage, useIntl } from "react-intl";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useForm } from "react-hook-form";
import { yupResolver } from "@hookform/resolvers/yup";
import * as yup from "yup";
import { isUndefined, isEmpty } from "lodash";
import { useCallback, useState } from "react";
import { useAppRouter } from "@infrastructure/hooks/useAppRouter";
import { api } from "@infrastructure/apis/api";
import { toast } from "react-toastify";
import { Link } from "react-router-dom";
import { AppRoute } from "routes";

interface RegisterFormModel {
    username: string;
    email: string;
    password: string;
    confirmPassword: string;
}

export const RegisterForm = () => {
    const { formatMessage } = useIntl();
    const { redirectToLogin } = useAppRouter();
    const [isSubmitting, setIsSubmitting] = useState(false);

    const schema = yup.object().shape({
        username: yup.string().required(formatMessage({ id: "globals.validations.requiredField" }, { fieldName: formatMessage({ id: "globals.username" }) })).min(3),
        email: yup.string().required(formatMessage({ id: "globals.validations.requiredField" }, { fieldName: formatMessage({ id: "globals.email" }) })).email(),
        password: yup.string().required(formatMessage({ id: "globals.validations.requiredField" }, { fieldName: formatMessage({ id: "globals.password" }) })).min(4),
        confirmPassword: yup.string().required(formatMessage({ id: "globals.validations.requiredField" }, { fieldName: formatMessage({ id: "globals.confirmPassword" }) })).oneOf([yup.ref("password")], "Passwords must match"),
    });

    const { register, handleSubmit, formState: { errors } } = useForm<RegisterFormModel>({
        defaultValues: { username: "", email: "", password: "", confirmPassword: "" },
        resolver: yupResolver(schema),
    });

    const submit = useCallback(async (data: RegisterFormModel) => {
        setIsSubmitting(true);
        try {
            await api.post("/api/v1/auth/register", {
                username: data.username,
                email: data.email,
                password: data.password,
            });
            toast.success("Account created successfully! Please login.");
            redirectToLogin();
        } catch (e: any) {
            toast.error(e.message || "Registration failed");
        } finally {
            setIsSubmitting(false);
        }
    }, [redirectToLogin]);

    return (
        <form className="min-w-[400px]" onSubmit={handleSubmit(submit)}>
            <Stack spacing={4} style={{ width: "100%" }}>
                <ContentCard title={formatMessage({ id: "globals.register" })}>
                    <div className="grid grid-cols-2 gap-y-5 gap-x-5">
                        <div className="col-span-2">
                            <FormControl fullWidth error={!isUndefined(errors.username)}>
                                <FormLabel required><FormattedMessage id="globals.username" /></FormLabel>
                                <OutlinedInput {...register("username")} placeholder={formatMessage({ id: "globals.placeholders.textInput" }, { fieldName: formatMessage({ id: "globals.username" }) })} />
                                <FormHelperText hidden={isUndefined(errors.username)}>{errors.username?.message}</FormHelperText>
                            </FormControl>
                        </div>
                        <div className="col-span-2">
                            <FormControl fullWidth error={!isUndefined(errors.email)}>
                                <FormLabel required><FormattedMessage id="globals.email" /></FormLabel>
                                <OutlinedInput {...register("email")} placeholder={formatMessage({ id: "globals.placeholders.textInput" }, { fieldName: formatMessage({ id: "globals.email" }) })} autoComplete="username" />
                                <FormHelperText hidden={isUndefined(errors.email)}>{errors.email?.message}</FormHelperText>
                            </FormControl>
                        </div>
                        <div className="col-span-2">
                            <FormControl fullWidth error={!isUndefined(errors.password)}>
                                <FormLabel required><FormattedMessage id="globals.password" /></FormLabel>
                                <OutlinedInput type="password" {...register("password")} placeholder={formatMessage({ id: "globals.placeholders.textInput" }, { fieldName: formatMessage({ id: "globals.password" }) })} autoComplete="new-password" />
                                <FormHelperText hidden={isUndefined(errors.password)}>{errors.password?.message}</FormHelperText>
                            </FormControl>
                        </div>
                        <div className="col-span-2">
                            <FormControl fullWidth error={!isUndefined(errors.confirmPassword)}>
                                <FormLabel required><FormattedMessage id="globals.confirmPassword" /></FormLabel>
                                <OutlinedInput type="password" {...register("confirmPassword")} placeholder={formatMessage({ id: "globals.placeholders.textInput" }, { fieldName: formatMessage({ id: "globals.confirmPassword" }) })} autoComplete="new-password" />
                                <FormHelperText hidden={isUndefined(errors.confirmPassword)}>{errors.confirmPassword?.message}</FormHelperText>
                            </FormControl>
                        </div>
                        <div className="col-span-2 flex justify-between items-center">
                            <Link to={AppRoute.Login} className="text-blue-600 hover:underline">
                                <FormattedMessage id="globals.accountAlready" />
                            </Link>
                            <Button type="submit" variant="contained" disabled={!isEmpty(errors) || isSubmitting}>
                                {!isSubmitting && <FormattedMessage id="globals.register" />}
                                {isSubmitting && <CircularProgress size={24} />}
                            </Button>
                        </div>
                    </div>
                </ContentCard>
            </Stack>
        </form>
    );
};
