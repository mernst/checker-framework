// @below-java21-jdk-skip-test

// @infer-jaifs-skip-test
// @infer-ajava-skip-test
// @infer-stubs-skip-test

// A binding variable nested in a record pattern, whose record component's type is a type variable,
// has that type variable as its type, including the type variable's lower bound.

public class RecordComponentTypeVariable {

  record Box<T>(T value) {}

  static <T> T unboxVar(Box<T> b) {
    if (b instanceof Box(var x)) {
      return x;
    }
    throw new Error();
  }

  static <T> T unboxExplicit(Box<T> b) {
    if (b instanceof Box<T>(T x)) {
      return x;
    }
    throw new Error();
  }

  static <T> T unboxSwitch(Box<T> b) {
    return switch (b) {
      case Box(var x) -> x;
    };
  }
}
