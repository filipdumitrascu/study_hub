import { createSlice } from "@reduxjs/toolkit";
import type { PayloadAction } from "@reduxjs/toolkit";
import { jwtDecode } from "jwt-decode";
import { ProfileState } from "./profileSlice.types";

const tokenKey = "token";

interface JwtPayload {
  sub: string;
  roles: string[];
  exp: number;
  iat: number;
}

const decodeToken = (token: string | null): ProfileState => {
  let decoded: JwtPayload | null = null;

  try {
    decoded = token !== null ? jwtDecode<JwtPayload>(token) : null;
  } catch {
    decoded = null;
    token = null;
    localStorage.removeItem(tokenKey);
  }

  const now = Date.now() / 1000;

  if (decoded?.exp && decoded.exp < now) {
    decoded = null;
    token = null;
    localStorage.removeItem(tokenKey);
  }

  return {
    loggedIn: token !== null,
    token: token ?? null,
    email: decoded?.sub ?? null,
    roles: decoded?.roles ?? [],
    exp: decoded?.exp ?? null,
  };
};

const getInitialState = (): ProfileState =>
    decodeToken(localStorage.getItem(tokenKey));

export const profileSlice = createSlice({
  name: "profile",
  initialState: getInitialState(),
  reducers: {
    setToken: (_, action: PayloadAction<string>) => {
      localStorage.setItem(tokenKey, action.payload);
      return decodeToken(action.payload);
    },
    resetProfile: () => {
      localStorage.removeItem(tokenKey);
      return {
        loggedIn: false,
        token: null,
        email: null,
        roles: [],
        exp: null,
      };
    },
  },
});

export const { setToken, resetProfile } = profileSlice.actions;
export const profileReducer = profileSlice.reducer;
