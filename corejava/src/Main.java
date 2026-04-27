//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    InterfaceDemo intr = new InterfaceDemo() {
        public void abstractMethod() {
            System.out.println("Hello World! from Abstract Method");
        }
    };

    intr.abstractMethod();
//    intr.print();
//    intr.print2();
//    InterfaceDemo.hello();
//    InterfaceDemo.hello2();


    InterfaceDemo intr2 = () -> System.out.println("Hello World! from Lambda");
    intr2.abstractMethod();
}
