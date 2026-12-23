import '../../styles/form.css';
import { useState, useEffect } from 'react';
import { criarDepartamento } from '../../services/departamentoService.js';
import { listarEnderecos } from '../../services/enderecoService.js';

const inicial = {
    id: '',
    nome: '',
    centroCusto: '',
    enderecoId: '',
};

export default function DepartamentosForm() {
    const [form, setForm] = useState(inicial);
    const [enderecos, setEnderecos] = useState([]);
    const [endereco, setEndereco] = useState(null);
    const [erro, setErro] = useState('');

    useEffect(() => {
        listarEnderecos()
            .then((data) => setEnderecos(data.content ?? data))
            .catch((err) => setErro(err.message));
    }, []);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSelectEndereco = (e) => {
        const id = e.target.value;
        setForm({ ...form, enderecoId: id });
        setEndereco(enderecos.find((x) => x.id === Number(id)) ?? null);
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setErro('');
        try {
            await criarDepartamento({
                id: Number(form.id),
                nome: form.nome,
                centroCusto: Number(form.centroCusto),
                enderecoId: Number(form.enderecoId),
            });
            alert('Departamento cadastrado');
            setForm(inicial);
            setEndereco(null);
        } catch (err) {
            setErro(err.message);
        }
    };

    return (
        <section className="center">
            <div className="form-head">
                <h1>Cadastro de Departamentos</h1>

                <form className="form" onSubmit={handleSubmit}>
                    <div className="form-wrapper">
                        <div>
                            <label htmlFor="id">ID</label>
                            <input id="id" name="id" type="text"
                                   value={form.id} onChange={handleChange} required />
                        </div>

                        <div>
                            <label htmlFor="nome">Nome</label>
                            <input id="nome" name="nome"
                                   value={form.nome} onChange={handleChange} required />
                        </div>

                        <div>
                            <label htmlFor="centroCusto">Centro de Custo</label>
                            <input id="centroCusto" name="centroCusto" type="text"
                                   value={form.centroCusto} onChange={handleChange} required />
                        </div>
                    </div>

                    <div>
                        <label htmlFor="enderecoId">Endereço</label>
                        <select id="enderecoId" name="enderecoId"
                                value={form.enderecoId} onChange={handleSelectEndereco} required>
                            <option value="">Selecione</option>
                            {enderecos.map((e) => (
                                <option key={e.id} value={e.id}>
                                    {e.rua}, {e.numero} - {e.bairro}
                                </option>
                            ))}
                        </select>
                    </div>

                    <div className="onlyread">
                        <div className="form-wrapper">
                            <div>
                                <label htmlFor="cep">CEP</label>
                                <input id="cep" value={endereco?.cep ?? ''} readOnly />
                            </div>
                            <div>
                                <label htmlFor="uf">UF</label>
                                <input id="uf" value={endereco?.uf ?? ''} readOnly />
                            </div>
                            <div>
                                <label htmlFor="cidade">Cidade</label>
                                <input id="cidade" value={endereco?.cidade ?? ''} readOnly />
                            </div>
                        </div>

                        <div className="form-wrapper">
                            <div>
                                <label htmlFor="bairro">Bairro</label>
                                <input id="bairro" value={endereco?.bairro ?? ''} readOnly />
                            </div>
                            <div>
                                <label htmlFor="rua">Rua</label>
                                <input id="rua" value={endereco?.rua ?? ''} readOnly />
                            </div>
                            <div>
                                <label htmlFor="numero">Número</label>
                                <input id="numero" value={endereco?.numero ?? ''} readOnly />
                            </div>
                        </div>

                        <div>
                            <label htmlFor="complemento">Complemento</label>
                            <input id="complemento" value={endereco?.complemento ?? ''} readOnly />
                        </div>
                    </div>

                    <button type="submit">Salvar</button>
                </form>
            </div>
        </section>
    );
}