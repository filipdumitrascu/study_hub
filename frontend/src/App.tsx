import { useOwnUserHasRole } from "@infrastructure/hooks/useOwnUser";
import { AppIntlProvider } from "@presentation/components/ui/AppIntlProvider";
import { ToastNotifier } from "@presentation/components/ui/ToastNotifier";
import { HomePage } from "@presentation/pages/HomePage";
import { LoginPage } from "@presentation/pages/LoginPage";
import { RegisterPage } from "@presentation/pages/RegisterPage";
import { SubjectsPage } from "@presentation/pages/SubjectsPage";
import { TasksPage } from "@presentation/pages/TasksPage";
import { FeedbackPage } from "@presentation/pages/FeedbackPage";
import { ProfilePage } from "@presentation/pages/ProfilePage";
import { Route, Routes } from "react-router-dom";
import { AppRoute } from "routes";
import { useAppSelector } from "@application/store";

export function App() {
    const { loggedIn } = useAppSelector((x) => x.profileReducer);
    const isAdmin = useOwnUserHasRole("ADMIN");

    return (
        <AppIntlProvider>
            <ToastNotifier />
            <Routes>
                <Route path={AppRoute.Index} element={<HomePage />} />
                <Route path={AppRoute.Login} element={<LoginPage />} />
                <Route path={AppRoute.Register} element={<RegisterPage />} />
                {loggedIn && <Route path={AppRoute.Subjects} element={<SubjectsPage />} />}
                {loggedIn && <Route path={AppRoute.Tasks} element={<TasksPage />} />}
                {loggedIn && <Route path={AppRoute.Feedback} element={<FeedbackPage />} />}
                {loggedIn && <Route path={AppRoute.Profile} element={<ProfilePage />} />}
            </Routes>
        </AppIntlProvider>
    );
}
