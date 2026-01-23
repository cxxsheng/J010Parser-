package com.cxxsheng.symbolic.parser;

import com.cxxsheng.core.Pair;
import com.cxxsheng.parser.AndroidResourceParser;

import java.util.ArrayList;
import java.util.List;

public class FunctionInfo {
    public String name;
    public String returnType;
    public List<Pair<String, String>> params = new ArrayList<>();
    public int startLine;
    public int endLine;
    public AndroidResourceParser.BlockContext blockContext;

}