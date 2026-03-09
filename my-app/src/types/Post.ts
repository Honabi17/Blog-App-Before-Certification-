import type { Comment } from "./Comment";
import type { UserSummary } from "./UserSummary";

export interface Post{
    id:number,
    title:string,
    content:string,
    publishedAt:string,
    author:UserSummary,
    comments: Comment[],

}