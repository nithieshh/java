public class inheritance {
    public class a {
        void display() {
            System.out.println("animal makes a sound");
        }
    }

    class b extends a {
        @Override
        void display() {
            System.out.println("dog barks");
        }

        class puppy {
            void display() {
                System.out.println("this puppy is from the class");
            }

        }
    }
}