import { MapPinHouse, Users, BuildingComplex } from 'lucide-react';
import { NavLink } from 'react-router';

import '../styles/settings.css';

export default function Settings() {

    return (
        <section>
            <div className='settings'>
                <div>
                    <h2>Formulários</h2>
                    <div className='settings-wrapper'>
                        <NavLink to="/enderecosForm">
                            <div>
                                <MapPinHouse />
                                <p>Endereços</p>
                            </div>
                        </NavLink>


                        <NavLink to="/departamentosForm">
                            <div>
                                <BuildingComplex />
                                <p>Departamentos</p>
                            </div>
                        </NavLink>


                        <NavLink to="/funcionariosForm">
                            <div>
                                <Users />
                                <p>Funcionários</p>
                            </div>
                        </NavLink>

                        <div></div>
                    </div>
                </div>

                <span></span>

                <div>
                    <h2>Formulários</h2>
                    <div className='settings-wrapper'>
                        <div></div>
                        <div></div>
                        <div></div>
                    </div>
                </div>

                <span></span>

               <div>
                    <h2>Formulários</h2>
                    <div className='settings-wrapper'>
                        <div></div>
                        <div></div>
                        <div></div>
                    </div>
                </div>
            </div>
        </section>
    );
}