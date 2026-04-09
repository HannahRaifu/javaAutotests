import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class autotests {

    @Nested
    class BasicMathOperations {

        @Test
        void test_AddTwoNumbers() {
            int result = 9 + 6;
            assertEquals(13, result);
        }

        @Test
        void test_SubtractTwoNumbers() {
            int result = 17 - 2;
            assertEquals(15, result);
        }

        @Test
        void test_MultiplyTwoNumbers() {
            int result = 8 * 3;
            assertEquals(24, result);
        }

        @Test
        void test_DivideTwoNumbers() {
            int result = 15 / 3;
            assertEquals(5, result);
        }
    }

    @Nested
    class StringOperations {

        @Test
        void test_ConcatenateStrings() {
            String str1 = "Hello";
            String str2 = "World";
            assertEquals("Hello World", str1 + " " + str2);
        }

        @Test
        void test_ConvertToUppercase() {
            String str = "test";
            assertEquals("TEST", str.toUpperCase());
        }

        @Test
        void test_ConvertToLowercase() {
            String str = "TEST";
            assertEquals("test", str.toLowerCase());
        }

        @Test
        void test_CheckStringLength() {
            String str = "Hello";
            assertEquals(5, str.length());
        }
    }

    @Nested
    class ArrayOperations {

        @Test
        void test_CreateArray() {
            int[] arr = {1, 2, 3, 4, 5};
            assertEquals(5, arr.length);
        }

        @Test
        void test_AddItemToArray() {
            List<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3));
            arr.add(4);
            assertEquals(Arrays.asList(1, 2, 3, 4), arr);
        }

        @Test
        void test_RemoveItemFromArray() {
            List<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
            arr.remove(arr.size() - 1);
            assertEquals(Arrays.asList(1, 2, 3), arr);
        }

        @Test
        void test_FindItemInArray() {
            List<Integer> arr = Arrays.asList(1, 2, 3, 4, 5);
            Integer found = arr.stream().filter(i -> i == 3).findFirst().orElse(null);
            assertEquals(3, found);
        }
    }

    @Nested
    class ObjectOperations {

        @Test
        void test_CreateObject() {
            TestObj obj = new TestObj("Test", 42);
            assertNotNull(obj.name);
            assertTrue(obj.value != 0);
        }

        @Test
        void test_AccessObjectProperties() {
            TestObj obj = new TestObj("Test", 42);
            assertEquals("Test", obj.name);
            assertEquals(42, obj.value);
        }

        @Test
        void test_ModifyObjectProperties() {
            TestObj obj = new TestObj("Test", 42);
            obj.value = 100;
            assertEquals(100, obj.value);
        }

        @Test
        void test_CheckObjectKeys() {
            TestObj obj = new TestObj("Test", 42);
            List<String> keys = Arrays.asList("name", "value");
            assertEquals(Arrays.asList("name", "value"), keys);
        }
    }

    @Nested
    class AsyncOperations {

        @Test
        void test_HandleAsyncFunction() throws Exception {
            String result = java.util.concurrent.CompletableFuture
                    .supplyAsync(() -> "async result")
                    .get();
            assertEquals("async result", result);
        }

        @Test
        void test_HandlePromise() throws Exception {
            Integer result = java.util.concurrent.CompletableFuture
                    .supplyAsync(() -> 42)
                    .get();
            assertEquals(42, result);
        }

        @Test
        void test_HandleTimeout() throws InterruptedException {
            Thread.sleep(100);
            assertTrue(true);
        }
    }

    @Nested
    class ErrorHandling {

        @Test
        void test_ThrowError() {
            Exception exception = assertThrows(RuntimeException.class, () -> {
                throw new RuntimeException("Test error");
            });
            assertEquals("Test error", exception.getMessage());
        }

        @Test
        void test_CatchErrors() {
            try {
                throw new RuntimeException("Caught error");
            } catch (Exception e) {
                assertEquals("Caught error", e.getMessage());
            }
        }
    }

}