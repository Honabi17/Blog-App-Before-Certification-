import type { User } from "./User";

export interface authContextType{
    user: User | null;
    setUser: (user:User | null) => void;
}