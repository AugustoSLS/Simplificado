import { request } from "./api";

export const criarDepartamento = (dados) =>
    request("/departamentos", { method: "POST", body: JSON.stringify(dados) });

export const listarDepartamentos = () => request('/departamentos');