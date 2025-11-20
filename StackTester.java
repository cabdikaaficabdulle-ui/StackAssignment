public class StackTester {
        public static void main(String[] args) {
            StackUsingArray stack = new StackUsingArray(3);

            stack.push("Apple");
            stack.push("Banana");
            stack.push("Cherry");
            stack.push("Date");

            stack.display();

            System.out.println("\nTop element is: " + stack.peek());
            System.out.println("Stack size: " + stack.size());

            stack.pop();
            stack.pop();

            stack.display();
            System.out.println("Is stack empty? " + stack.isEmpty());
        }
}