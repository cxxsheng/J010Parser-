package com.cxxsheng;

import com.cxxsheng.parser.AndroidResourceLexer;
import com.cxxsheng.parser.AndroidResourceParser;
import com.cxxsheng.symbolic.executor.MainExecutor;
import com.cxxsheng.symbolic.parser.MainHandler;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) throws IOException {

        InputStream input = Main.class.getClassLoader().getResourceAsStream("AndroidResource.bt");
        CharStream charStream = CharStreams.fromStream(input);
        AndroidResourceLexer lexer = new AndroidResourceLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        AndroidResourceParser parser = new AndroidResourceParser(tokens);
        ParseTree tree = parser.file();

        MainHandler handler = new MainHandler();

        ParseTreeWalker walker = new ParseTreeWalker();
        walker.walk(handler, tree);

        MainExecutor executor = new MainExecutor(tree, handler);
        executor.Exec();




    }
}