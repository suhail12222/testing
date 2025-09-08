package com.testingapp.Testing;

import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.hamcrest.MatcherAssert.assertThat;

@Slf4j
@SpringBootTest
class TestingApplicationTests {

	@Test
	void contextLoads() {
	}

    @AfterAll
    static void afterAll(){
        System.out.println("i am after all and i am class property that is why i am static");
    }
    @BeforeAll
    static void beforeAllMethods(){
        log.info("i am static means i am class property and i will run before all the methods");

    }
    @AfterEach
    void afterEachMethod(){
        log.info("i am the after each method and i will run after each method as a bodyguard");
    }
    @BeforeEach
    void beforeEachMethod(){
        log.info("i am the before each method and i will run before each method as a bodyguard");

    }

 @Test
 @DisplayName("this is my first test case welcome to this era of world")
    void setup(){
        log.info("i am setting up");
 }

 @Test
@Disabled//i am disabling this method right now
    void login(){
        log.info("i am logging in");

 }
 // al the annotations are from junit.jupiter.api package
    //all the annotations are as :
    // @Test : to make a method as test case
    // @BeforeAll : to make a method run before all the methods in the class and
    // it should be static because it is class property
    // @AfterAll : to make a method run after all the methods in the class and
    // it should be static because it is class property
    // @BeforeEach : to make a method run before each method in the class
    // @AfterEach : to make a method run after each method in the class
    // @Disabled : to disable a method
    // @DisplayName : to give a custom name to the test case
    // Assertions : to validate the test case (it is a class not an annotation
    // it is from org.assertj.core.api package
    @Test
    void testAssertions(){
        int a=10;
        int b=20;
int result=a+b;
     log.info(  ""); Assertions.assertThat(result).isGreaterThan(20);
        Assertions.assertThat(result).isLessThan(40);
        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result).isEqualTo(30);
        Assertions.assertThat(result).isInstanceOf(Integer.class);
        Assertions.assertThat(add(a,b)).isEqualTo(30);
        Assertions.assertThat(add(a,b)).isGreaterThan(20);
        Assertions.assertThat(add(a,b)).isLessThan(40);
        Assertions.assertThat(add(a,b)).isNotNull();
        Assertions.assertThat(add(a,b)).isInstanceOf(Integer.class)
        ;
    }
    @Test
    void testSub(){
        int a=10;int b=5;
        int result=sub(a,b);
        Assertions.assertThat(sub(a,b)).isEqualTo(5).isGreaterThan(4).isLessThan(6).isInstanceOf(Integer.class).isNotNull();
        log.info("the subtraction of {} and {} is {}",a,b,sub(a,b));
    }




    @Test
    void TestGreet(){
        Assertions.assertThat(greet()).isEqualTo("hello world").startsWith("he").endsWith("ld").isLessThan("hamza is good boy").containsAnyOf("hello,world");
        log.info(greet());
    }

int add(int a,int b){
        return a+b;
}
String greet(){
        return "hello world";
}
int sub(int a,int b){
        return a-b;
}
// common assertj methods
    //on numbers assertThat() .isEqualTo() , isNotEqualTo() , isGreaterThan() , isLessThan() , isGreaterThanOrEqualTo() , isLessThanOrEqualTo() , isBetween() , isCloseTo() , isPositive() , isNegative() , isZero()
    //on strings assertThat() .isEqualTo() , isNotEqualTo() , contains() , doesNotContain() , startsWith() , endsWith() , isEmpty() , isNotEmpty() , hasSize() , matches() , isBlank() , isNotBlank() , isEqualToIgnoringCase() , isEqualToIgnoringWhitespace() , containsIgnoringCase() , containsIgnoringWhitespace()
    //on boolean assertThat() .isTrue() , isFalse() , isEqualTo() , isNotEqualTo() , isNull() , isNotNull()
    //on colleation and array assertThat() .isEmpty() , isNotEmpty() , hasSize() , contains() , doesNotContain() , containsExactly() , containsExactlyInAnyOrder() , containsOnly() , containsAnyOf() , doesNotHaveDuplicates() , isSubsetOf() , isEqualTo() , isNotEqualTo() , isInstanceOf() , isNotInstanceOf()
    //exception assertThatThrownBy() .isInstanceOf() , hasMessage() , hasNoCause() , hasRootCause() , hasStackTraceContaining() , hasStackTraceNotContaining() , hasSuppressed() , hasNoSuppressed() , hasMessageContaining() , hasMessageNotContaining() , hasMessageStartingWith() , hasMessageEndingWith(), hasCauseInstanceOf(), hasRootCauseInstanceOf()
    //===============================letus Practice on exceptions now=========================================
@Test
void testDivideTwoNumber_WhenDenominatorIsZero_ShouldThrowArithmeticException(){
        int a=10;int b=0;
      assertThatThrownBy(()->divide(a,b)).isInstanceOf(ArithmeticException.class).hasMessage("/ by zero");
       log.info("denominator is zero so it will throw ArithmeticException");
    }
   @Test
   void testDivide(){
        int a=10;int b=2;
        double result=divide(a,b);
        log.info("result of {} and {} is {}",a,b,result);
   }
    double divide(int a,int b){
        try{
            return a/b;
        }catch (ArithmeticException e){

            log.error("ArithmaticException Occured"+e.getLocalizedMessage());
            throw new ArithmeticException(e.getLocalizedMessage());
        }
    }
}
