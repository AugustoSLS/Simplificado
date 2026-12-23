import { request } from "./api";

export const criarFuncionario = (dados) =>
    request("/funcionarios", { method: "POST", body: JSON.stringify(dados) });