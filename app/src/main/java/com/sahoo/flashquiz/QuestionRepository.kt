package com.sahoo.flashquiz

object QuestionRepository {
    fun getQuestions(topic: String): List<Question> {
        return when (topic) {
            // CSE Topics
            "Java" -> listOf(
                Question("What is Java?", "A high-level programming language.", listOf("Coffee", "Car", "Language", "Fruit"), 2),
                Question("Which keyword is used to create an object in Java?", "new", listOf("create", "new", "make", "instance"), 1),
                Question("Who developed Java?", "James Gosling", listOf("James Gosling", "Steve Jobs", "Bill Gates", "Mark Zuckerberg"), 0),
                Question("Which access modifier makes a member visible only within its own class?", "private", listOf("public", "protected", "default", "private"), 3),
                Question("What is the parent class of all classes in Java?", "Object", listOf("String", "Main", "Object", "Class"), 2)
            )
            "Python" -> listOf(
                Question("Which keyword is used to define a function in Python?", "def", listOf("func", "define", "def", "function"), 2),
                Question("Is Python an interpreted language?", "Yes", listOf("Yes", "No", "Only on Windows", "Only on Linux"), 0),
                Question("Which data type is used to store multiple items in a single variable?", "List", listOf("String", "Integer", "Float", "List"), 3),
                Question("What is the correct way to start a 'for' loop in Python?", "for x in y:", listOf("for x in y:", "for x to y:", "for (x=0; x<y; x++)", "foreach x in y"), 0),
                Question("How do you insert COMMENTS in Python code?", "# comment", listOf("// comment", "/* comment */", "# comment", "-- comment"), 2)
            )
            "Data Structures" -> listOf(
                Question("Which data structure uses LIFO (Last In First Out)?", "Stack", listOf("Queue", "Stack", "Linked List", "Tree"), 1),
                Question("What is the time complexity of searching in a Hash Table (average case)?", "O(1)", listOf("O(n)", "O(log n)", "O(1)", "O(n^2)"), 2),
                Question("A tree where each node has at most two children is called?", "Binary Tree", listOf("Binary Tree", "AVL Tree", "B-Tree", "Red-Black Tree"), 0),
                Question("Which data structure is best for BFS (Breadth-First Search)?", "Queue", listOf("Stack", "Queue", "Priority Queue", "Heap"), 1),
                Question("What is a linear data structure?", "Array", listOf("Tree", "Graph", "Array", "Trie"), 2)
            )
            "Operating Systems" -> listOf(
                Question("What is a deadlock?", "A situation where two or more processes are blocked forever.", listOf("A fast process", "A locked file", "System restart", "Process blocked forever"), 3),
                Question("Which scheduling algorithm is non-preemptive?", "First Come First Serve", listOf("Round Robin", "FCFS", "Priority", "Shortest Job First"), 1),
                Question("What is Virtual Memory?", "A memory management technique that provides an 'idealized' view of storage.", listOf("Extra RAM", "Idealized storage view", "Disk space", "Cache memory"), 1),
                Question("What is the main function of the Kernel?", "Resource management", listOf("User interface", "Resource management", "File editing", "Internet browsing"), 1),
                Question("Which part of OS is responsible for process management?", "Process Manager", listOf("Memory Manager", "File Manager", "Process Manager", "Device Manager"), 2)
            )
            "Networking" -> listOf(
                Question("What does HTTP stand for?", "Hypertext Transfer Protocol", listOf("Hypertext Transfer Protocol", "High Text Transfer Process", "Hyperlink Text Technical Protocol", "Home Tool Transfer Program"), 0),
                Question("Which layer is responsible for end-to-end communication?", "Transport Layer", listOf("Physical Layer", "Network Layer", "Transport Layer", "Application Layer"), 2),
                Question("What is an IP address?", "A unique string of numbers separated by periods.", listOf("A name", "A password", "A unique ID for devices", "A website URL"), 2),
                Question("Which protocol is used to send emails?", "SMTP", listOf("HTTP", "FTP", "SMTP", "TCP"), 2),
                Question("What is the port number for HTTPS?", "443", listOf("80", "21", "25", "443"), 3)
            )
            "Database Management" -> listOf(
                Question("What does SQL stand for?", "Structured Query Language", listOf("Structured Question Language", "Simple Query Language", "Structured Query Language", "Sorted Query Language"), 2),
                Question("What is a Primary Key?", "A special relational database table column designated to uniquely identify all table records.", listOf("Main door key", "Unique record identifier", "Duplicate key", "Password"), 1),
                Question("Which command is used to remove all records from a table?", "TRUNCATE", listOf("DELETE", "REMOVE", "DROP", "TRUNCATE"), 3),
                Question("Which join returns all records when there is a match in either left or right table?", "Full Outer Join", listOf("Inner Join", "Left Join", "Right Join", "Full Outer Join"), 3),
                Question("What is ACID in DBMS?", "Set of properties for transactions", listOf("A type of database", "A query language", "Set of properties for transactions", "Security protocol"), 2)
            )

            // ECE Topics
            "Digital Electronics" -> listOf(
                Question("Which gate is known as the universal gate?", "NAND/NOR", listOf("AND", "OR", "NOT", "NAND"), 3),
                Question("What is the binary equivalent of decimal 5?", "101", listOf("100", "101", "110", "111"), 1),
                Question("Which flip-flop is used as a basic memory element?", "SR Flip-Flop", listOf("JK", "D", "T", "SR"), 3),
                Question("How many bits are there in a nibble?", "4 bits", listOf("2 bits", "4 bits", "8 bits", "16 bits"), 1),
                Question("Which code is also known as 8-4-2-1 code?", "BCD", listOf("Gray", "Excess-3", "BCD", "ASCII"), 2)
            )
            "Microprocessors" -> listOf(
                Question("What is the bit size of 8085 microprocessor?", "8-bit", listOf("4-bit", "8-bit", "16-bit", "32-bit"), 1),
                Question("Which register is used as an accumulator in 8085?", "A Register", listOf("B", "C", "D", "A"), 3),
                Question("What is the purpose of Program Counter (PC)?", "Stores address of next instruction", listOf("Stores data", "Counts loops", "Stores address of next instruction", "Arithmetic operations"), 2),
                Question("How many address lines are there in 8085?", "16", listOf("8", "12", "16", "20"), 2),
                Question("Which interrupt has the highest priority in 8085?", "TRAP", listOf("INTR", "RST 7.5", "TRAP", "RST 6.5"), 2)
            )
            "VLSI" -> listOf(
                Question("What does VLSI stand for?", "Very Large Scale Integration", listOf("Very Large System Integration", "Very Low Scale Integration", "Very Large Scale Integration", "Versatile Light Scale Integration"), 2),
                Question("Which material is most commonly used in IC fabrication?", "Silicon", listOf("Germanium", "Silicon", "Copper", "Gold"), 1),
                Question("What is the full form of CMOS?", "Complementary Metal-Oxide-Semiconductor", listOf("Complex Metal-Oxide-Semiconductor", "Complementary Metal-Oxide-Semiconductor", "Common Metal-Oxide-Semiconductor", "Current Metal-Oxide-Semiconductor"), 1),
                Question("What is the basic building block of a digital circuit in VLSI?", "Transistor", listOf("Resistor", "Capacitor", "Transistor", "Diode"), 2),
                Question("Moore's Law relates to?", "Number of transistors on a chip", listOf("Battery life", "Transistor count", "Processor speed", "Internet speed"), 1)
            )
            "Communication Systems" -> listOf(
                Question("What is Modulation?", "The process of varying one or more properties of a periodic waveform.", listOf("Mixing signals", "Varying waveform properties", "Amplifying sound", "Filtering noise"), 1),
                Question("What is the full form of AM?", "Amplitude Modulation", listOf("Angle Modulation", "Area Modulation", "Amplitude Modulation", "Active Modulation"), 2),
                Question("Which component is used for frequency selection?", "Filter", listOf("Amplifier", "Oscillator", "Filter", "Modulator"), 2),
                Question("What is Bandwidth?", "The difference between upper and lower frequencies.", listOf("Signal strength", "Transmission speed", "Frequency range", "Data size"), 2),
                Question("Which antenna is omnidirectional?", "Dipole", listOf("Parabolic", "Yagi-Uda", "Dipole", "Horn"), 2)
            )
            "Signals and Systems" -> listOf(
                Question("What is a unit step signal?", "A signal that is zero for negative time and one for positive time.", listOf("Periodic signal", "Pulse signal", "Unit step signal", "Ramp signal"), 2),
                Question("Which transform is used for continuous-time signals?", "Fourier Transform", listOf("Z-Transform", "Laplace Transform", "Fourier Transform", "Discrete Transform"), 2),
                Question("A system is stable if its impulse response is?", "Absolutely integrable", listOf("Zero", "Infinite", "Absolutely integrable", "Differentiable"), 2),
                Question("What is a causal system?", "Output depends only on present and past inputs", listOf("Predicts future", "Feedback system", "Causal system", "Linear system"), 2),
                Question("Periodic signals repeat after a fixed?", "Time period", listOf("Amplitude", "Frequency", "Time period", "Phase"), 2)
            )
            "Control Systems" -> listOf(
                Question("What is a closed-loop system?", "A system that uses feedback to maintain its output.", listOf("Simple system", "Open system", "Feedback system", "Linear system"), 2),
                Question("What is the transfer function?", "The ratio of the Laplace transform of the output to the input.", listOf("Gain", "Ratio of output/input Laplace", "System speed", "Error signal"), 1),
                Question("Which criterion is used to determine stability?", "Routh-Hurwitz", listOf("Bode Plot", "Nyquist", "Routh-Hurwitz", "All of these"), 3),
                Question("What is the steady-state error?", "Difference between desired and actual output", listOf("Initial error", "Steady-state error", "Maximum overshoot", "Rise time"), 1),
                Question("Which controller reduces steady-state error to zero?", "Integral Controller", listOf("Proportional", "Derivative", "Integral", "None"), 2)
            )
            else -> emptyList()
        }
    }
}
