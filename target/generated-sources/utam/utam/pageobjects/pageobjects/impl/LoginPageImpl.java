package utam.pageobjects.pageobjects.impl;

import utam.pageobjects.pageobjects.LoginPage;
import utam.core.framework.base.PageMarker;
import utam.core.framework.base.BaseRootPageObject;
import utam.core.framework.base.ElementLocation;
import utam.core.framework.base.ElementMarker;
import utam.core.element.BasicElement;
import utam.core.framework.element.BasePageElement;

/**
 * SauceDemo login page created from JSON resources/utam/pageobjects/loginPage.utam.json
 *
 * @author UTAM
 * @version 1.0.0
 */
@PageMarker.Find(css = ".login_container")
public final class LoginPageImpl extends BaseRootPageObject implements LoginPage {

  @ElementMarker.Find(css = "#user-name")
  private ElementLocation usernameInput;

  @ElementMarker.Find(css = "#login-button")
  private ElementLocation loginButton;

  @ElementMarker.Find(css = "#password")
  private ElementLocation passwordInput;

  /**
   * method getUsernameInput
   *
   * @return UsernameInputElement
   */
  @Override
  public final UsernameInputElement getUsernameInput() {
    BasicElement root = this.getRootElement();
    return basic(root, this.usernameInput)
        .build(UsernameInputElement.class, UsernameInputElementImpl.class);
  }

  /**
   * method getPasswordInput
   *
   * @return PasswordInputElement
   */
  @Override
  public final PasswordInputElement getPasswordInput() {
    BasicElement root = this.getRootElement();
    return basic(root, this.passwordInput)
        .build(PasswordInputElement.class, PasswordInputElementImpl.class);
  }

  /**
   * method getLoginButton
   *
   * @return LoginButtonElement
   */
  @Override
  public final LoginButtonElement getLoginButton() {
    BasicElement root = this.getRootElement();
    return basic(root, this.loginButton)
        .build(LoginButtonElement.class, LoginButtonElementImpl.class);
  }

  public static class UsernameInputElementImpl extends BasePageElement
      implements UsernameInputElement {}

  public static class PasswordInputElementImpl extends BasePageElement
      implements PasswordInputElement {}

  public static class LoginButtonElementImpl extends BasePageElement
      implements LoginButtonElement {}
}
