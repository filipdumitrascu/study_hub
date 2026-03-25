import { WebsiteLayout } from "presentation/layouts/WebsiteLayout";
import { Typography } from "@mui/material";
import { Fragment, memo } from "react";
import { useIntl } from "react-intl";
import { Seo } from "@presentation/components/ui/Seo";
import { ContentCard } from "@presentation/components/ui/ContentCard";
import { useAppSelector } from "@application/store";
import { Link } from "react-router-dom";
import { AppRoute } from "routes";

export const HomePage = memo(() => {
  const { formatMessage } = useIntl();
  const { loggedIn } = useAppSelector((x) => x.profileReducer);

  return (
      <Fragment>
        <Seo title="StudyHub | Home" />
        <WebsiteLayout>
          <div className="pl-[50px] pr-[50px]">
            <ContentCard title={formatMessage({ id: "globals.welcome" })}>
              <Typography paragraph>
                  {formatMessage({ id: "globals.homeDescription" })}
              </Typography>
              {!loggedIn && (
                  <div className="flex gap-4 mt-4">
                    <Link
                        to={AppRoute.Login}
                        className="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700"
                    >
                      {formatMessage({ id: "globals.login" })}
                    </Link>
                    <Link
                        to={AppRoute.Register}
                        className="bg-gray-600 text-white px-6 py-2 rounded hover:bg-gray-700"
                    >
                      {formatMessage({ id: "globals.register" })}
                    </Link>
                  </div>
              )}
              {loggedIn && (
                  <div className="flex gap-4 mt-4">
                    <Link
                        to={AppRoute.Subjects}
                        className="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700"
                    >
                      {formatMessage({ id: "globals.subjects" })}
                    </Link>
                    <Link
                        to={AppRoute.Tasks}
                        className="bg-green-600 text-white px-6 py-2 rounded hover:bg-green-700"
                    >
                      {formatMessage({ id: "globals.tasks" })}
                    </Link>
                  </div>
              )}
            </ContentCard>
          </div>
        </WebsiteLayout>
      </Fragment>
  );
});
