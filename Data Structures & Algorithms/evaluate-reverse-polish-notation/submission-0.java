class Solution {
    public int evalRPN(String[] tokens) {
        if (tokens == null || tokens.length == 0) {
            return 0;
        }

        int result = Integer.parseInt(tokens[0]);

        if (tokens.length == 1) {
            return result;
        }

        if (tokens.length % 2 == 0) {
            throw new IllegalArgumentException(
                "Expected an initial operand followed by operand–operator pairs"
            );
        }

        int i = 1;
        while (i < tokens.length) {
            int operand = Integer.parseInt(tokens[i++]);
            String operator = tokens[i++];

            switch (operator) {
                case "+":
                    result = add(result, operand);
                    break;
                case "-":
                    result = subtract(result, operand);
                    break;
                case "/":
                    result = division(result, operand);
                    break;
                case "*":
                    result = multiplication(result, operand);
                    break;
                default:
                    throw new IllegalArgumentException(
                        "Unknown operator: " + operator
                    );
            }
        }

        return result;
    }
    int add(int a, int b) {
        return a + b;
    }

    int subtract(int a, int b) {
        return a - b;
    }

    int division(int a, int b) {
        return a / b;
    }

    int multiplication(int a, int b) {
        return a * b;
    }
}
