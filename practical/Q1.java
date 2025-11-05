// Here's a complete guide to help you **install and configure the JDK**, then **compile and run a basic Java program** — perfect for beginners or anyone setting up Java for the first time.

// ---

// ## 🛠️ Step 1: Install the JDK (Java Development Kit)

// ### 🔹 Windows / macOS / Linux
// 1. Go to the official [Oracle JDK download page](https://www.oracle.com/java/technologies/javase-downloads.html) or use [OpenJDK](https://jdk.java.net/).
// 2. Download the latest stable version (e.g., JDK 21).
// 3. Run the installer and follow the setup instructions.

// ---

// ## ⚙️ Step 2: Configure Environment Variables

// ### 🔹 Windows
// 1. Open **System Properties** → **Advanced** → **Environment Variables**.
// 2. Under **System Variables**, click **New**:
//    - **Variable name**: `JAVA_HOME`
//    - **Variable value**: path to your JDK folder (e.g., `C:\Program Files\Java\jdk-21`)
// 3. Edit the **Path** variable:
//    - Add: `%JAVA_HOME%\bin`

// ### 🔹 macOS/Linux
// Add the following to your shell config file (`.bashrc`, `.zshrc`, or `.bash_profile`):

// ```bash
// export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-21.jdk/Contents/Home
// export PATH=$JAVA_HOME/bin:$PATH
// ```

// Then run:

// ```bash
// source ~/.bashrc  # or your shell config file
// ```

// ---

// ## ✅ Step 3: Verify Installation

// Run this in your terminal or command prompt:

// ```bash
// java -version
// javac -version
// ```

// You should see the installed version of Java and the compiler.

// ---

// ## 🧪 Step 4: Write a Basic Java Program

// Create a file named `HelloWorld.java`:

// ```java
// public class HelloWorld {
//     public static void main(String[] args) {
//         System.out.println("Hello, Java!");
//     }
// }
// ```

// ---

// ## 🧵 Step 5: Compile the Program

// Open terminal or command prompt in the folder where `HelloWorld.java` is saved:

// ```bash
// javac HelloWorld.java
// ```

// This creates a `HelloWorld.class` file (bytecode).

// ---

// ## 🚀 Step 6: Run the Program

// ```bash
// java HelloWorld
// ```

// You should see:

// ```
// Hello, Java!
// ```

// ---

// ## 🧠 Bonus: Compile & Run in One Line (Linux/macOS)

// ```bash
// javac HelloWorld.java && java HelloWorld
// ```

// ---

// Would you like to see how to use an IDE like IntelliJ or VS Code for Java development next?