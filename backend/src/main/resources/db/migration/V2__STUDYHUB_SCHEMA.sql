SET search_path = project, pg_catalog;

-- User Profile (one-to-one with users)
CREATE TABLE user_profile (
    id uuid,
    bio text,
    avatar_url text,
    university text,
    year integer,
    user_id uuid NOT NULL UNIQUE,
    PRIMARY KEY (id),
    FOREIGN KEY (user_id) REFERENCES project.users (id) ON DELETE CASCADE
);

-- Subject
CREATE TABLE subject (
     id uuid,
     name text NOT NULL,
     description text,
     semester integer,
     created_at timestamp NOT NULL DEFAULT now(),
     PRIMARY KEY (id)
);

-- User-Subject join table (many-to-many)
CREATE TABLE user_subject (
      user_id uuid NOT NULL,
      subject_id uuid NOT NULL,
      PRIMARY KEY (user_id, subject_id),
      FOREIGN KEY (user_id) REFERENCES project.users (id) ON DELETE CASCADE,
      FOREIGN KEY (subject_id) REFERENCES project.subject (id) ON DELETE CASCADE
);

-- Task (one to many with subject)
CREATE TABLE task (
    id uuid,
    title text NOT NULL,
    description text,
    deadline timestamp,
    completed boolean NOT NULL DEFAULT false,
    priority integer NOT NULL DEFAULT 0,
    created_at timestamp NOT NULL DEFAULT now(),
    subject_id uuid NOT NULL,
    user_id uuid NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (subject_id) REFERENCES project.subject (id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES project.users (id) ON DELETE CASCADE
);

-- Tag
CREATE TABLE tag (
    id uuid,
    name text NOT NULL,
    color text DEFAULT '#6B7280',
    PRIMARY KEY (id)
);

-- Task-Tag join table (many-to-many)
CREATE TABLE task_tag (
    task_id uuid NOT NULL,
    tag_id uuid NOT NULL,
    PRIMARY KEY (task_id, tag_id),
    FOREIGN KEY (task_id) REFERENCES project.task (id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES project.tag (id) ON DELETE CASCADE
);

-- Feedback
CREATE TABLE feedback (
    id uuid,
    rating integer NOT NULL,
    category text NOT NULL,
    anonymous boolean NOT NULL DEFAULT false,
    message text,
    created_at timestamp NOT NULL DEFAULT now(),
    user_id uuid NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (user_id) REFERENCES project.users (id) ON DELETE CASCADE
);
