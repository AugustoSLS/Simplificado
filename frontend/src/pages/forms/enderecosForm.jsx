import { useState } from 'react';
import { criarEndereco } from '../../services/enderecoService.js';

import '../../styles/form.css';


const UFS = ['AC','AL','AP','AM','BA','CE','DF','ES','GO','MA','MT','MS',
    'MG','PA','PB','PR','PE','PI','RJ','RN','RS','RO','RR','SC','SP','SE','TO'];

const inicial = {
    uf: '',
    cidade: '',
    bairro: '',
    rua: '',
    numero: '',
    complemento: '',
    cep: '',
};

export default function EnderecosForm() {
    const [form, setForm] = useState(inicial);
    const [erro, setErro] = useState('');

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setErro('');
        try {
            await criarEndereco(form);
            setForm(inicial);
        } catch (err) {
            setErro(err.message);
        }
    };

    return (
        <section className="center">
            <div className="form-head">
                <h1> Cadastro de Endereços </h1>
                <form className="form" onSubmit={handleSubmit}>
                    <div className="form-wrapper">
                        <div>
                            <label htmlFor="cep">CEP</label>
                            <input id="cep" name="cep" pattern="\d{5}-?\d{3}"
                                   value={form.cep} onChange={handleChange} required />
                        </div>

                        <div>
                            <label htmlFor="uf">UF</label>
                            <input id="uf" name="uf" list="ufList" maxLength={2}
                                   value={form.uf} onChange={handleChange} required />
                            <datalist id="ufList">
                                {UFS.map((uf) => (
                                    <option key={uf} value={uf} />
                                ))}
                            </datalist>
                        </div>

                        <div>
                            <label htmlFor="cidade">Cidade</label>
                            <input id="cidade" name="cidade"
                                   value={form.cidade} onChange={handleChange} required />
                        </div>
                    </div>

                    <div className="form-wrapper">
                        <div>
                            <label htmlFor="bairro">Bairro</label>
                            <input id="bairro" name="bairro"
                                   value={form.bairro} onChange={handleChange} required />
                        </div>

                        <div>
                            <label htmlFor="rua">Rua</label>
                            <input id="rua" name="rua"
                                   value={form.rua} onChange={handleChange} required />
                        </div>

                        <div>
                            <label htmlFor="numero">Número</label>
                            <input id="numero" name="numero"
                                   value={form.numero} onChange={handleChange} required />
                        </div>
                    </div>

                    <div>
                        <label htmlFor="complemento">Complemento</label>
                        <input id="complemento" name="complemento"
                               value={form.complemento} onChange={handleChange} />
                    </div>

                    <button type="submit">Salvar</button>
                </form>
            </div>
        </section>
    );
}