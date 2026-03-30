package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos del modal de registro de DemoBlaze.
 */
public class SignUpModalUI {

    public static final Target SIGNUP_MODAL =
            Target.the("modal de registro")
                  .locatedBy("#signInModal");

    public static final Target USERNAME_FIELD =
            Target.the("campo de usuario para registro")
                  .locatedBy("#sign-username");

    public static final Target PASSWORD_FIELD =
            Target.the("campo de contraseña para registro")
                  .locatedBy("#sign-password");

    public static final Target SIGNUP_SUBMIT_BUTTON =
            Target.the("botón de envío de registro")
                  .locatedBy("#signInModal .modal-footer .btn-primary");

    public static final Target CLOSE_MODAL_BUTTON =
            Target.the("botón de cerrar modal de registro")
                  .locatedBy("#signInModal .btn-secondary");
}

