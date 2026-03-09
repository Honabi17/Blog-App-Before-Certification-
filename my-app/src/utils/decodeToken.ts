import type { UserFromToken } from "../types/User";

export function decodeToken(token: string): UserFromToken | null {
  try {
    const payload = token.split(".")[1];
    const json = atob(payload);
    return JSON.parse(json) as UserFromToken;
  } catch (e) {
    console.error("Invalid token", e);
    return null;
  }
}
