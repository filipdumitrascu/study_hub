export interface ProfileState {
    loggedIn: boolean;
    token: string | null;
    email: string | null;
    roles: string[];
    exp: number | null;
}
