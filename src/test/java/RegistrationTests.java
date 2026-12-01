import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.RegistrationPage;
import testdata.RandomizedTestData;
import utils.BaseTest;
import static io.qameta.allure.Allure.step;
import static testdata.TestData.*;



public class RegistrationTests extends BaseTest {

    RandomizedTestData randomData = new RandomizedTestData();
    RegistrationPage registrationPage = new RegistrationPage();


    @Test
    @DisplayName("Успешная регистрация FULL с генерацией случайных данных")
    @Owner("Gizatullina Rimma")
    void successfullRegistrationFull_withFaker() {
        step("Open registration page", () ->
            registrationPage.openPage());
        step("Fill registration form", () -> {
            registrationPage.typeFirstName(randomData.firstName)
                    .typeLastName(randomData.lastName)
                    .typeUserEmail(randomData.userEmail)
                    .setGender(randomData.gender)
                    .typeUserNumber(randomData.userNumber)
                    .setDateOfBirth(randomData.dateOfBirthDate, randomData.dateOfBirthMonth, randomData.dateOfBirthYear)
                    .setSubject(randomData.subjects)
                    .setHobbies(randomData.hobbies)
                    .uploadFile(uploadPicture)
                    .typeCurrentAddress(randomData.currentAddress)
                    .setStateAndCity(randomData.state, randomData.city)
                    .submitForm();
                });
        step("Check registration form results",() -> {
            registrationPage.checkModalOpen(modalTitleText)
                    .checkField("Student Name", randomData.firstName + " " + randomData.lastName)
                    .checkField("Student Email", randomData.userEmail)
                    .checkField("Gender", randomData.gender)
                    .checkField("Mobile", randomData.userNumber)
                    .checkField("Date of Birth", randomData.dateOfBirthDate + " " + randomData.dateOfBirthMonth + "," + randomData.dateOfBirthYear)
                    .checkField("Subjects", randomData.subjects)
                    .checkField("Hobbies", randomData.hobbies)
                    .checkField("Address", randomData.currentAddress)
                    .checkField("Picture", uploadPicture)
                    .checkField("State and City", randomData.state + " " + randomData.city);
//        sleep(4000);
        });
    }

    @Test
    @DisplayName("Успешная регистрация FULL с заданными данными")
    void successfullRegistrationFull() {

        registrationPage.openPage()
                .typeFirstName(userName)
                .typeLastName(lastName)
                .typeUserEmail(userEmail)
                .setGender(gender)
                .typeUserNumber(userNumber)
                .setDateOfBirth(dateOfBirthDate, dateOfBirthMonthLetters, dateOfBirthYear)
                .setSubject(subjectsInput)
                .setHobbies(hobbies)
                .uploadFile(uploadPicture)
                .typeCurrentAddress(currentAddress)
                .setStateAndCity(state, city)
                .submitForm();

        registrationPage.checkModalOpen(modalTitleText)
                .checkField("Student Name", userName + " " + lastName)
                .checkField("Student Email", userEmail)
                .checkField("Gender", gender)
                .checkField("Mobile", userNumber)
                .checkField("Date of Birth", dateOfBirthDate + " " + dateOfBirthMonthLetters + "," + dateOfBirthYear )
                .checkField("Subjects", subjectsInput)
                .checkField("Hobbies", hobbies)
                .checkField("Address", currentAddress)
                .checkField("Picture", uploadPicture)
                .checkField("State and City", state + " " + city );

    }

    @Test
    @DisplayName("Негативный тест. Все пустые")
    void negativeEmpty(){
        registrationPage.openPage()
                .submitForm()
                .checkNegative();
    }

    @Test
    @DisplayName("Негативный тест. Не выбран пол")
    void negativeEmptyGender(){
        registrationPage.openPage()
                .typeFirstName(userName)
                .typeLastName(lastName)
                .typeUserNumber(userNumber)
                .submitForm()
                .checkNegative();
   }

  @Test
  @DisplayName("Негативный тест. Не введена фамилия")
    void negativeEmptyLastName(){
      registrationPage.openPage()
              .typeFirstName(userName)
              .setGender(gender)
              .typeUserNumber(userNumber)
              .submitForm()
              .checkNegative();
  }
}
