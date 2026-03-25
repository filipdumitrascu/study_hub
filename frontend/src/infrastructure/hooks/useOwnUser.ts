import { useAppSelector } from "@application/store";

export const useOwnUser = () => {
    const { email, roles, loggedIn } = useAppSelector((x) => x.profileReducer);
    return { email, roles, loggedIn };
};

export const useOwnUserHasRole = (role: string) => {
    const { roles } = useAppSelector((x) => x.profileReducer);
    return roles.includes(role);
};

export const useTokenHasExpired = () => {
    const { loggedIn, exp } = useAppSelector((x) => x.profileReducer);
    const now = Date.now() / 1000;
    return {
        loggedIn,
        hasExpired: !exp || exp < now,
    };
};
