import { useCallback } from "react";
import { useNavigate } from "react-router-dom";
import { AppRoute } from "routes";

export const useAppRouter = () => {
    const navigate = useNavigate();

    const redirectToHome = useCallback(() => navigate(AppRoute.Index), [navigate]);
    const redirectToLogin = useCallback(() => navigate(AppRoute.Login), [navigate]);
    const redirectToSubjects = useCallback(() => navigate(AppRoute.Subjects), [navigate]);
    const redirectToTasks = useCallback(() => navigate(AppRoute.Tasks), [navigate]);
    const redirectToFeedback = useCallback(() => navigate(AppRoute.Feedback), [navigate]);
    const redirectToProfile = useCallback(() => navigate(AppRoute.Profile), [navigate]);

    return {
        redirectToHome,
        redirectToLogin,
        redirectToSubjects,
        redirectToTasks,
        redirectToFeedback,
        redirectToProfile,
        navigate,
    };
};
