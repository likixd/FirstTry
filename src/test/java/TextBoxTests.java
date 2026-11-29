//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import pages.TextBoxPage;
//
//import static com.codeborne.selenide.Configuration.*;
//import static com.codeborne.selenide.Selenide.closeWebDriver;
//import static testdata.TestData.*;
//
//public class TextBoxTests {
//    TextBoxPage textBoxPage = new TextBoxPage();
//
//
//    @BeforeAll
//    static void beforeAll(){
//        browserSize= "1920x1080";
//        baseUrl = "https://qa-guru.github.io";
//    }
////оставила для себя, закомментировала потому что запускаться с ним не нравится, так как сайт открывается через раз
//    @AfterEach
//    void afterAll() {
//        closeWebDriver();
//    }
//
//    @Test
//    void successfulRegistration() {
//        textBoxPage.openPage()
//                .typeUserName(userName)
//                .typeUserEmail(userEmail)
//                .typeUserCurrentAddress(currentAddress)
//                .typeUserPermanentAddress(permanentAddress)
//                .submitForm()
//                .checkField("name", userName)
//                .checkField("email", userEmail)
//                .checkField("currentAddress", currentAddress)
//                .checkField("permanentAddress", permanentAddress);
//    }
//
//    // этот тест в корне неверный, проверки тут нет на этой форме, хоть что туда пиши, всё равно, даже все пустые поля
////    @Test
////    void negativeIncorrectEmail() {
////
////        textBoxPage.openPage()
////                .typeIncorrectUserEmail()
////                .submitForm()
////                .checkNegative();
////    }
//
////    @Test
////    void successfulRegistration_old() {
////
////        $("#userName").setValue(userName);
////        $("#userEmail").setValue(userEmail);
////        $("#currentAddress").setValue(currentAddress);
////        $("#permanentAddress").setValue(permanentAddress);
////        $("#submit").click();
////
////        $("#output").shouldBe(visible);
////        $("#output #name").shouldHave(text(userName));
////        $("#output #email").shouldHave(text(userEmail));
////        $("#output #currentAddress").shouldHave(text(currentAddress));
////        $("#output #permanentAddress").shouldHave(text(permanentAddress));
////        sleep(5000);
////    }
//
////    @Test
////    void negativeIncorrectEmail_old() {
////        open("/one-page-form/text-box");
////        $("#userName").setValue(userName);
////        $("#userEmail").setValue(incorrectUserEmail);
////        $("#submit").click();
////        $("#output").shouldNotBe(visible);
////        sleep(5000);
////    }
//}
