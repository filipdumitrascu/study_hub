import { useCallback } from "react";
import Button from "@mui/material/Button";
import HomeIcon from "@mui/icons-material/Home";
import { Link } from "react-router-dom";
import { AppRoute } from "routes";
import { useIntl } from "react-intl";
import { useAppDispatch, useAppSelector } from "@application/store";
import { IconButton } from "@mui/material";
import { resetProfile } from "@application/state-slices";
import { useAppRouter } from "@infrastructure/hooks/useAppRouter";
import { NavbarLanguageSelector } from "@presentation/components/ui/NavbarLanguageSelector/NavbarLanguageSelector";

export const Navbar = () => {
  const { formatMessage } = useIntl();
  const { loggedIn } = useAppSelector((x) => x.profileReducer);
  const dispatch = useAppDispatch();
  const { redirectToHome } = useAppRouter();

  const logout = useCallback(() => {
    dispatch(resetProfile());
    redirectToHome();
  }, [dispatch, redirectToHome]);

  return (
      <div className="w-full">
        <div className="w-full top-0 z-50 fixed bg-app-blue">
          <div className="px-2 flex items-center text-white gap-2">
            <Link className="shrink-0 h-10 w-10" to={AppRoute.Index}>
              <IconButton>
                <HomeIcon style={{ color: "white" }} fontSize="large" />
              </IconButton>
            </Link>

            <div className="px-5 w-full flex items-center gap-2">
              {loggedIn && (
                  <>
                    <Link to={AppRoute.Subjects} className="p-4 font-semibold text-white hover:bg-app-dark-blue rounded-md">
                      {formatMessage({ id: "globals.subjects" })}
                    </Link>
                    <Link to={AppRoute.Tasks} className="p-4 font-semibold text-white hover:bg-app-dark-blue rounded-md">
                      {formatMessage({ id: "globals.tasks" })}
                    </Link>
                    <Link to={AppRoute.Feedback} className="p-4 font-semibold text-white hover:bg-app-dark-blue rounded-md">
                      {formatMessage({ id: "globals.feedback" })}
                    </Link>
                    <Link to={AppRoute.Profile} className="p-4 font-semibold text-white hover:bg-app-dark-blue rounded-md">
                      {formatMessage({ id: "globals.profile" })}
                    </Link>
                  </>
              )}

              <div className="ml-auto p-4 flex items-center gap-5">
                <NavbarLanguageSelector />
                {!loggedIn && (
                    <>
                      <Button color="inherit">
                        <Link className="text-white" to={AppRoute.Login}>
                          {formatMessage({ id: "globals.login" })}
                        </Link>
                      </Button>
                      <Button color="inherit">
                        <Link className="text-white" to={AppRoute.Register}>
                          {formatMessage({ id: "globals.register" })}
                        </Link>
                      </Button>
                    </>
                )}
                {loggedIn && (
                    <Button onClick={logout} color="inherit">
                      {formatMessage({ id: "globals.logout" })}
                    </Button>
                )}
              </div>
            </div>
          </div>
          <div className="bg-app-dark-blue min-h-1.5" />
        </div>
        <div className="w-full top-0 z-49" style={{ height: 64 }} />
      </div>
  );
};
