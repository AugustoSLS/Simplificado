import '../../styles/form.css';
import { useState, useEffect } from 'react';
import { criarFuncionario } from '../../services/funcionariosService.js';
import { listarDepartamentos } from "../../services/departamentoService.js";

const inicial = {
    nome: '',
    email: '',
    departamentoId: '',
};

export default function FuncionariosForm() {
    const [form, setForm] = useState(inicial);
    const [departamentos, setDepartamentos] = useState([]);
    const [departamento, setDepartamento] = useState(null);
    const [erro, setErro] = useState('');

    useEffect(() => {
        listarDepartamentos()
            .then((data) => setDepartamentos(data.content ?? data))
            .catch((err) => setErro(err.message));
    }, []);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSelectDepartamento = (e) => {
        const id = e.target.value;
        setForm({ ...form, departamentoId: id });
        setDepartamento(departamentos.find((x) => x.id === Number(id)) ?? null);
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setErro('');
        try {
            await criarFuncionario({
                nome: form.nome,
                email: form.email,
                departamentoId: Number(form.departamentoId),
            });
            setForm(inicial);
            setDepartamento(null);
        } catch (err) {
            setErro(err.message);
        }
    };

    return (
        <section className="center">
            <div className="form-head">
                <h1>Cadastro de Funcionarios</h1>

                <form className="form" onSubmit={handleSubmit}>
                    <div className="form-wrapper">
                        <div>
                            <label htmlFor="nome">Nome</label>
                            <input id="nome" name="nome" type="text"
                                   value={form.nome} onChange={handleChange} required />
                        </div>

                        <div>
                            <label htmlFor="email">Email</label>
                            <input id="email" name="email" type="email"
                                   value={form.email} onChange={handleChange} required />
                        </div>
                    </div>

                        <div className="form-wrapper">
                            <div className="dep-select">
                                <label htmlFor="departamentoId">Departamento</label>
                                <select id="departamentoId" name="departamentoId"
                                        value={form.departamentoId} onChange={handleSelectDepartamento} required>
                                    <option value="">Selecione</option>
                                    {departamentos.map((e) => (
                                        <option key={e.id} value={e.id}>{e.id}</option>
                                    ))}
                                </select>
                            </div>

                            <div className="onlyread">
                                <label htmlFor="depNome">Nome</label>
                                <input id="depNome" value={departamento?.nome ?? ''} readOnly />
                            </div>

                            <div className="onlyread short">
                                <label htmlFor="centroCusto">Centro</label>
                                <input id="centroCusto" value={departamento?.centroCusto ?? ''} readOnly />
                            </div>
                        </div>
                    <button type="submit">Salvar</button>
                </form>
            </div>
        </section>
    );
}