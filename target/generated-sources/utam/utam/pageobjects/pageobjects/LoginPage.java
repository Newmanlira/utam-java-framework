package utam.pageobjects.pageobjects;

import utam.core.element.Editable;
import utam.core.framework.base.RootPageObject;
import utam.core.element.Clickable;

/**
 * SauceDemo login page created from JSON resources/utam/pageobjects/loginPage.utam.json
 *
 * @author UTAM
 * @version 1.0.0
 */
public interface LoginPage extends RootPageObject {

  /**
   * method getUsernameInput
   *
   * @return UsernameInputElement
   */
  UsernameInputElement getUsernameInput();

  /**
   * method getPasswordInput
   *
   * @return PasswordInputElement
   */
  PasswordInputElement getPasswordInput();

  /**
   * method getLoginButton
   *
   * @return LoginButtonElement
   */
  LoginButtonElement getLoginButton();

  interface UsernameInputElement extends Editable {}

  interface PasswordInputElement extends Editable {}

  interface LoginButtonElement extends Clickable {}
}
