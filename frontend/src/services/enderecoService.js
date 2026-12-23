import { request } from "./api";

export const criarEndereco = (dados) =>
    request("/enderecos", { method: "POST", body: JSON.stringify(dados) });

export const listarEnderecos = () => request('/enderecos');