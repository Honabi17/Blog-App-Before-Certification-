export type CategoryFormProps = {
    initialName?: string,
    buttonLabel: string,
    onSubmit: (name:string) => Promise<void>,
}