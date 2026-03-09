import {useAuthContext} from "../hooks/context/AuthContext";

export function useAuth(){
    return useAuthContext();
}