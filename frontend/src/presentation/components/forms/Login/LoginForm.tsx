import { Button, CircularProgress, FormControl, FormHelperText, FormLabel, Stack, OutlinedInput } from "@mui/material";
import { FormattedMessage, useIntl } from "react-intl";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useForm } from "react-hook-form";
import { yupResolver } from "@hookform/resolvers/yup";
import * as yup from "yup";
import { isUndefined, isEmpty } from "lodash";
import { useCallback, useState } from "react";
import { useAppDispatch } from "@application/store";
import { setToken } from "@application/state-slices";
import { useAppRouter } from "@infrastructure/hooks/useAppRouter";
import { api } from "@infrastructure/apis/api";
import { LoginResponse } from "@infrastructure/apis/types";
import { toast } from "react-toastify";
import { Link } from "react-router-dom";
import { AppRoute } from "routes";

interface LoginFormModel {
    email: string;
    password: string;
}

export const LoginForm = () => {
    const { formatMessage } = useIntl();
    const dispatch = useAppDispatch();
    const { redirectToHome } = useAppRouter();
    const [isSubmitting, setIsSubmitting] = useState(false);

    const schema = yup.object().shape({
        email: yup.string().required(formatMessage({ id: "globals.validations.requiredField" }, { fieldName: formatMessage({ id: "globals.email" }) })).email(),
        password: yup.string().required(formatMessage({ id: "globals.validations.requiredField" }, { fieldName: formatMessage({ id: "globals.password" }) })),
    });

    const { register, handleSubmit, formState: { errors } } = useForm<LoginFormModel>({
        defaultValues: { email: "", password: "" },
        resolver: yupResolver(schema),
    });

    const submit = useCallback(async (data: LoginFormModel) => {
        setIsSubmitting(true);
        try {
            const result = await api.post<LoginResponse>("/api/v1/auth/login", data);
            dispatch(setToken(result.access_token));
            toast.success(formatMessage({ id: "notifications.messages.authenticationSuccess" }));
            redirectToHome();
        } catch (e: any) {
            toast.error(e.message || "Login failed");
        } finally {
            setIsSubmitting(false);
        }
    }, [dispatch, redirectToHome, formatMessage]);

    return (
        <form className="min-w-[400px]" onSubmit={handleSubmit(submit)}>
            <Stack spacing={4} style={{ width: "100%" }}>
                <ContentCard title={formatMessage({ id: "globals.login" })}>
                    <div className="grid grid-cols-2 gap-y-5 gap-x-5">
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
                                <OutlinedInput type="password" {...register("password")} placeholder={formatMessage({ id: "globals.placeholders.textInput" }, { fieldName: formatMessage({ id: "globals.password" }) })} autoComplete="current-password" />
                                <FormHelperText hidden={isUndefined(errors.password)}>{errors.password?.message}</FormHelperText>
                            </FormControl>
                        </div>
                        <div className="col-span-2 flex justify-between items-center">
                            <Link to={AppRoute.Register} className="text-blue-600 hover:underline">
                                {formatMessage({ id: "globals.register" })}
                            </Link>
                            <Button type="submit" variant="contained" disabled={!isEmpty(errors) || isSubmitting}>
                                {!isSubmitting && <FormattedMessage id="globals.submit" />}
                                {isSubmitting && <CircularProgress size={24} />}
                            </Button>
                        </div>
                    </div>
                </ContentCard>
            </Stack>
        </form>
    );
};
