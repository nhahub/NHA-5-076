package testing;

import com.opencart.pages.HomePage;
import com.opencart.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ReviewTest extends BaseTest {

    private static final String VALID_NAME = "Tester Review";
    private static final String VALID_TEXT = "This is a valid review text for the iPhone product.";

    private ProductPage openIphoneReviews() {
        ProductPage product = new HomePage(driver).search("iPhone").openFirstProduct();
        product.openReviewsTab();
        return product;
    }

    @Test
    public void validReviewShowsSuccessMessage() {
        ProductPage product = openIphoneReviews();

        product.submitReview(VALID_NAME, VALID_TEXT, 5);

        String msg = product.getReviewSuccessMessage();
        Assert.assertTrue(msg.contains("Thank you for your review"),
                "Success message not shown. Actual: " + msg);
    }

    @Test
    public void emptyNameShowsError() {
        ProductPage product = openIphoneReviews();

        product.submitReview("", VALID_TEXT, 4);

        Assert.assertFalse(product.getAuthorError().isEmpty(), "Name error not shown");
    }

    @Test
    public void shortNameShowsError() {
        ProductPage product = openIphoneReviews();

        product.submitReview("ab", VALID_TEXT, 4);

        Assert.assertFalse(product.getAuthorError().isEmpty(), "Short name error not shown");
    }

    @Test
    public void shortReviewTextShowsError() {
        ProductPage product = openIphoneReviews();

        product.submitReview(VALID_NAME, "Too short", 4);

        Assert.assertFalse(product.getTextError().isEmpty(), "Short text error not shown");
    }

    @Test
    public void missingRatingShowsError() {
        ProductPage product = openIphoneReviews();

        product.submitReview(VALID_NAME, VALID_TEXT, 0);

        Assert.assertFalse(product.getRatingError().isEmpty(), "Rating error not shown");
    }

    @Test
    public void emptyFormShowsAllErrors() {
        ProductPage product = openIphoneReviews();

        product.submitReview("", "", 0);

        Assert.assertFalse(product.getAuthorError().isEmpty(), "Name error not shown");
        Assert.assertFalse(product.getTextError().isEmpty(), "Text error not shown");
        Assert.assertFalse(product.getRatingError().isEmpty(), "Rating error not shown");
    }
}