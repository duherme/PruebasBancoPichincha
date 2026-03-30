package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos del modal de inicio de sesión de DemoBlaze.
 */
public class LoginModalUI {

    public static final Target LOGIN_MODAL =
            Target.the("modal de login")
                  .locatedBy("#logInModal");

    public static final Target USERNAME_FIELD =
            Target.the("campo de usuario")
                  .locatedBy("#loginusername");

    public static final Target PASSWORD_FIELD =
            Target.the("campo de contraseña")
                  .locatedBy("#loginpassword");

    public static final Target LOGIN_SUBMIT_BUTTON =
            Target.the("botón de envío de login")
                  .locatedBy("#logInModal .modal-footer .btn-primary");

    public static final Target CLOSE_MODAL_BUTTON =
            Target.the("botón de cerrar modal de login")
                  .locatedBy("#logInModal .btn-secondary");
}

