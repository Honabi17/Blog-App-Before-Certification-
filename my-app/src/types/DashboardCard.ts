export interface Action{
    label:string,
    to:string,
}

export interface Props{
    title:string,
    icon:string,
    actions:Action[];
}