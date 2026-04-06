package crud.spring.util;

public class AppConstants {

    // HTTP Status Messages
    public static final String SUCCESS = "Success";
    public static final String ERROR = "Error";
    public static final String CREATED = "Created";
    public static final String UPDATED = "Updated";
    public static final String DELETED = "Deleted";
    public static final String FOUND = "Found";
    public static final String NOT_FOUND = "Not Found";

    // Error Messages
    public static final String PRODUCT_NOT_FOUND = "Product not found";
    public static final String PRODUCT_NAME_REQUIRED = "Product name is required";
    public static final String PRODUCT_PRICE_REQUIRED = "Product price is required";
    public static final String PRODUCT_PRICE_INVALID = "Product price must be greater than zero";
    public static final String PRODUCT_QUANTITY_INVALID = "Product quantity cannot be negative";
    public static final String PRODUCT_ALREADY_EXISTS = "Product with this name already exists";
    public static final String INVALID_PRODUCT_ID = "Invalid product ID";
    public static final String INVALID_CATEGORY = "Invalid category";

    // Validation
    public static final int MAX_PRODUCT_NAME_LENGTH = 100;
    public static final int MIN_PRODUCT_PRICE = 1;
    public static final int MIN_PRODUCT_QUANTITY = 0;

    // API Endpoints
    public static final String API_BASE_PATH = "/api";
    public static final String PRODUCT_API_PATH = "/api/products";

    // Cache Keys
    public static final String CACHE_KEY_ALL_PRODUCTS = "all_products";
    public static final String CACHE_KEY_PRODUCT_BY_ID = "product_by_id";
    public static final String CACHE_KEY_PRODUCTS_BY_CATEGORY = "products_by_category";

    // Pagination
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;

    // Sorting
    public static final String DEFAULT_SORT_BY = "productId";
    public static final String SORT_ORDER_ASC = "asc";
    public static final String SORT_ORDER_DESC = "desc";
}
