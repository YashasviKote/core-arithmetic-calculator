function calculate(operator) {
    let a = parseFloat(document.getElementById("num1").value);
    let b = parseFloat(document.getElementById("num2").value);

    if (isNaN(a) || isNaN(b)) {
        show("Please enter both numbers");
        return;
    }

    let result;

    switch (operator) {
        case '+':
            result = a + b;
            break;
        case '-':
            result = a - b;
            break;
        case '*':
            result = a * b;
            break;
        case '/':
            if (b === 0) {
                show("Cannot divide by zero");
                return;
            }
            result = a / b;
            break;
    }

    show("Result: " + result);
}

function show(msg) {
    document.getElementById("result").innerText = msg;
}
