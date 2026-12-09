import { Users } from 'lucide-react';
import { NavLink } from 'react-router';


import '../styles/settings.css';

export default function Settings() {

    return (
        <section>
            <div className='settings'>
                <div>
                    <h2>Formulários</h2>
                    <div className='settings-wrapper'>
                        <div>
                            <NavLink to="/">
                                <Users />
                            </NavLink>
                        </div>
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