package view;

import controller.ControllerImpl;
import model.expression.*;
import model.state.*;
import model.statement.*;
import model.type.*;
import model.value.*;
import repository.RepositoryImpl;

public class Interpreter {
    public static void main(String[] args) {

        // Example 1: int v; v=2; Print(v)
        Statement ex1 = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "v"),
                new CompoundStatement(
                        new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                        new PrintStatement(new VariableExpression("v"))
                )
        );
        ProgramState prg1 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex1);
        ControllerImpl ctr1 = new ControllerImpl(new RepositoryImpl("log1.txt"));
        ctr1.addProgram(prg1);

        // Example 2: int a; a=2+3*5; int b; b=a+1; Print(b)
        Statement ex2 = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "a"),
                new CompoundStatement(
                        new AssignmentStatement(
                                new BinaryOperatorExpression("+",
                                        new ConstantExpression(new IntegerValue(2)),
                                        new BinaryOperatorExpression("*",
                                                new ConstantExpression(new IntegerValue(3)),
                                                new ConstantExpression(new IntegerValue(5)))
                                ),
                                "a"
                        ),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new IntType(), "b"),
                                new CompoundStatement(
                                        new AssignmentStatement(
                                                new BinaryOperatorExpression("+",
                                                        new VariableExpression("a"),
                                                        new ConstantExpression(new IntegerValue(1))
                                                ),
                                                "b"
                                        ),
                                        new PrintStatement(new VariableExpression("b"))
                                )
                        )
                )
        );
        ProgramState prg2 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex2);
        ControllerImpl ctr2 = new ControllerImpl(new RepositoryImpl("log2.txt"));
        ctr2.addProgram(prg2);

        // Example 3: bool a; int v; a=true; (If a Then v=2 Else v=3); Print(v)
        Statement ex3 = new CompoundStatement(
                new VariableDeclarationStatement(new BoolType(), "a"),
                new CompoundStatement(
                        new VariableDeclarationStatement(new IntType(), "v"),
                        new CompoundStatement(
                                new AssignmentStatement(new ConstantExpression(new BooleanValue(true)), "a"),
                                new CompoundStatement(
                                        new IfStatement(
                                                new VariableExpression("a"),
                                                new AssignmentStatement(new ConstantExpression(new IntegerValue(2)), "v"),
                                                new AssignmentStatement(new ConstantExpression(new IntegerValue(3)), "v")
                                        ),
                                        new PrintStatement(new VariableExpression("v"))
                                )
                        )
                )
        );
        ProgramState prg3 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex3);
        ControllerImpl ctr3 = new ControllerImpl(new RepositoryImpl("log3.txt"));
        ctr3.addProgram(prg3);

        // Example 4: File Operations (Open, Read, Close)
        Statement ex4 = new CompoundStatement(
                new VariableDeclarationStatement(new StringType(), "varf"),
                new CompoundStatement(
                        new AssignmentStatement(new ConstantExpression(new StringValue("test.in")), "varf"),
                        new CompoundStatement(
                                new OpenRFileStatement(new VariableExpression("varf")),
                                new CompoundStatement(
                                        new VariableDeclarationStatement(new IntType(), "varc"),
                                        new CompoundStatement(
                                                new ReadFileStatement(new VariableExpression("varf"), "varc"),
                                                new CompoundStatement(
                                                        new PrintStatement(new VariableExpression("varc")),
                                                        new CompoundStatement(
                                                                new ReadFileStatement(new VariableExpression("varf"), "varc"),
                                                                new CompoundStatement(
                                                                        new PrintStatement(new VariableExpression("varc")),
                                                                        new CloseRFileStatement(new VariableExpression("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
        ProgramState prg4 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex4);
        ControllerImpl ctr4 = new ControllerImpl(new RepositoryImpl("log4.txt"));
        ctr4.addProgram(prg4);

        // Example 5: Heap Allocation (New, Ref)
        Statement ex5 = new CompoundStatement(
                new VariableDeclarationStatement(new RefType(new IntType()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new RefType(new RefType(new IntType())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")),
                                                new PrintStatement(new VariableExpression("a"))
                                        )
                                )
                        )
                )
        );
        ProgramState prg5 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex5);
        ControllerImpl ctr5 = new ControllerImpl(new RepositoryImpl("log5.txt"));
        ctr5.addProgram(prg5);

        // Example 6: Garbage Collector Test (Reading Heap)
        Statement ex6 = new CompoundStatement(
                new VariableDeclarationStatement(new RefType(new IntType()), "v"),
                new CompoundStatement(
                        new NewStatement("v", new ConstantExpression(new IntegerValue(20))),
                        new CompoundStatement(
                                new VariableDeclarationStatement(new RefType(new RefType(new IntType())), "a"),
                                new CompoundStatement(
                                        new NewStatement("a", new VariableExpression("v")),
                                        new CompoundStatement(
                                                new NewStatement("v", new ConstantExpression(new IntegerValue(30))),
                                                new PrintStatement(
                                                        new ReadHeapExpression(new ReadHeapExpression(new VariableExpression("a")))
                                                )
                                        )
                                )
                        )
                )
        );
        ProgramState prg6 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex6);
        ControllerImpl ctr6 = new ControllerImpl(new RepositoryImpl("log6.txt"));
        ctr6.addProgram(prg6);

        // Example 7: While Statement
        Statement ex7 = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "v"),
                new CompoundStatement(
                        new AssignmentStatement(new ConstantExpression(new IntegerValue(4)), "v"),
                        new CompoundStatement(
                                new WhileStatement(
                                        new BinaryOperatorExpression(">", new VariableExpression("v"), new ConstantExpression(new IntegerValue(0))),
                                        new CompoundStatement(
                                                new PrintStatement(new VariableExpression("v")),
                                                new AssignmentStatement(new BinaryOperatorExpression("-", new VariableExpression("v"), new ConstantExpression(new IntegerValue(1))), "v")
                                        )
                                ),
                                new PrintStatement(new VariableExpression("v"))
                        )
                )
        );
        ProgramState prg7 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex7);
        ControllerImpl ctr7 = new ControllerImpl(new RepositoryImpl("log7.txt"));
        ctr7.addProgram(prg7);

        // Example 8: Concurrent Execution (Fork) - Previously Ex 9
        // int v; Ref int a; v=10; new(a,22);
        // fork(wH(a,30); v=32; print(v); print(rH(a)));
        // print(v); print(rH(a))
        Statement ex8 = new CompoundStatement(
                new VariableDeclarationStatement(new IntType(), "v"),
                new CompoundStatement(
                        new VariableDeclarationStatement(new RefType(new IntType()), "a"),
                        new CompoundStatement(
                                new AssignmentStatement(new ConstantExpression(new IntegerValue(10)), "v"),
                                new CompoundStatement(
                                        new NewStatement("a", new ConstantExpression(new IntegerValue(22))),
                                        new CompoundStatement(
                                                new ForkStatement(
                                                        new CompoundStatement(
                                                                new WriteHeapStatement("a", new ConstantExpression(new IntegerValue(30))),
                                                                new CompoundStatement(
                                                                        new AssignmentStatement(new ConstantExpression(new IntegerValue(32)), "v"),
                                                                        new CompoundStatement(
                                                                                new PrintStatement(new VariableExpression("v")),
                                                                                new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                                                        )
                                                                )
                                                        )
                                                ),
                                                new CompoundStatement(
                                                        new PrintStatement(new VariableExpression("v")),
                                                        new PrintStatement(new ReadHeapExpression(new VariableExpression("a")))
                                                )
                                        )
                                )
                        )
                )
        );
        ProgramState prg8 = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(), new MapFileTable(), new MapHeap(), ex8);
        ControllerImpl ctr8 = new ControllerImpl(new RepositoryImpl("log8.txt"));
        ctr8.addProgram(prg8);

        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0", "Exit"));
        menu.addCommand(new RunExample("1", ex1.toString(), ctr1));
        menu.addCommand(new RunExample("2", ex2.toString(), ctr2));
        menu.addCommand(new RunExample("3", ex3.toString(), ctr3));
        menu.addCommand(new RunExample("4", ex4.toString(), ctr4));
        menu.addCommand(new RunExample("5", ex5.toString(), ctr5));
        menu.addCommand(new RunExample("6", ex6.toString(), ctr6));
        menu.addCommand(new RunExample("7", ex7.toString(), ctr7));
        menu.addCommand(new RunExample("8", ex8.toString(), ctr8));
        menu.show();
    }
}