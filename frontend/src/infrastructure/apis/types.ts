// Auth
export interface LoginRequest {
    email: string;
    password: string;
}

export interface RegisterRequest {
    username: string;
    email: string;
    password: string;
}

export interface LoginResponse {
    access_token: string;
    token_type: string;
    expires_in: number;
}

// Subject
export interface Subject {
    id: string;
    name: string;
    description: string | null;
    semester: number | null;
    createdAt: string;
    taskCount: number;
}

export interface CreateSubjectRequest {
    name: string;
    description?: string;
    semester?: number;
}

export interface UpdateSubjectRequest {
    name?: string;
    description?: string;
    semester?: number;
}

// Task
export interface Task {
    id: string;
    title: string;
    description: string | null;
    deadline: string | null;
    completed: boolean;
    priority: number;
    createdAt: string;
    subjectId: string;
    subjectName: string;
    tags: Tag[];
}

export interface CreateTaskRequest {
    title: string;
    description?: string;
    deadline?: string;
    priority?: number;
    subjectId: string;
    tagNames?: string[];
}

export interface UpdateTaskRequest {
    title?: string;
    description?: string;
    deadline?: string;
    completed?: boolean;
    priority?: number;
    tagNames?: string[];
}

// Tag
export interface Tag {
    id: string;
    name: string;
    color: string;
}

// Feedback
export interface CreateFeedbackRequest {
    rating: number;
    category: string;
    anonymous: boolean;
    message?: string;
}

export interface Feedback {
    id: string;
    rating: number;
    category: string;
    anonymous: boolean;
    message: string | null;
    createdAt: string;
    username: string;
}

// UserProfile
export interface UserProfile {
    id: string | null;
    bio: string | null;
    avatarUrl: string | null;
    university: string | null;
    year: number | null;
    username: string;
    email: string;
}

export interface UpdateProfileRequest {
    bio?: string;
    avatarUrl?: string;
    university?: string;
    year?: number;
}

// Pagination
export interface PagedResponse<T> {
    content: T[];
    totalPages: number;
    totalElements: number;
    number: number;
    size: number;
    first: boolean;
    last: boolean;
    empty: boolean;
}
