import java.util.*;
import java.util.regex.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

class CodeAnalyzer {
    private final String code;
    private final Map<String, Object> variables = new ConcurrentHashMap<>();
    private final Map<String, Pattern> patterns = new HashMap<>();
    
    public CodeAnalyzer(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Code cannot be null or empty");
        }
        this.code = code;
        initPatterns();
    }
    
    private void initPatterns() {
        patterns.put("declaration", Pattern.compile("(int|String|double|boolean|float|long|char)\\s+(\\w+)\\s*=?.*"));
        patterns.put("assignment", Pattern.compile("(\\w+)\\s*=\\s*(.*)"));
        patterns.put("loop", Pattern.compile(".*(for|while|do)\\s*\\(.*"));
        patterns.put("condition", Pattern.compile("(if|else\\s+if)\\s*\\(.*"));
        patterns.put("method", Pattern.compile("(\\w+)\\s*\\([^)]*\\)"));
        patterns.put("print", Pattern.compile("System\\.(out|err)\\.(print|println)\\s*\\((.*)\\)"));
    }

    public Map<Integer, AnalysisResult> analyze() {
        Map<Integer, AnalysisResult> analysis = new LinkedHashMap<>();
        String[] lines = code.split("\\n");
        
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty() || line.startsWith("//") || line.startsWith("/*")) {
                continue;
            }
            analysis.put(i+1, analyzeStatement(line, i+1));
        }
        return analysis;
    }
    
    private AnalysisResult analyzeStatement(String line, int lineNum) {
        Matcher m;
        
        if ((m = patterns.get("declaration").matcher(line)).find()) {
            String type = m.group(1);
            String varName = m.group(2);
            Object value = line.contains("=") ? evaluateExpression(line.split("=")[1].trim()) : getDefaultValue(type);
            variables.put(varName, value);
            return new AnalysisResult("DECLARATION", varName + " (" + type + ") = " + value, 2);
        }
        
        // Assignment
        if ((m = patterns.get("assignment").matcher(line)).find() && variables.containsKey(m.group(1))) {
            String varName = m.group(1);
            Object value = evaluateExpression(m.group(2));
            variables.put(varName, value);
            return new AnalysisResult("ASSIGNMENT", varName + " = " + value, 1);
        }
        
        // Loops
        if ((m = patterns.get("loop").matcher(line)).find()) {
            String loopType = m.group(1);
            return new AnalysisResult("LOOP", loopType + " loop detected", 3);
        }
        
        // Conditionals
        if ((m = patterns.get("condition").matcher(line)).find()) {
            return new AnalysisResult("CONDITION", "Conditional branch", 2);
        }
        
        // Print statements
        if ((m = patterns.get("print").matcher(line)).find()) {
            String content = m.group(3);
            return new AnalysisResult("OUTPUT", "Print: " + evaluateExpression(content), 1);
        }
        
        // Method calls
        if ((m = patterns.get("method").matcher(line)).find()) {
            return new AnalysisResult("METHOD", "Call: " + m.group(1) + "()", 1);
        }
        
        return new AnalysisResult("STATEMENT", line, 1);
    }
    
    private Object evaluateExpression(String expr) {
        expr = expr.trim().replace(";", "");
        
        // String literal
        if (expr.startsWith("\"") && expr.endsWith("\"")) {
            return expr.substring(1, expr.length()-1);
        }
        
        // Number
        if (expr.matches("-?\\d+")) {
            return Integer.parseInt(expr);
        }
        
        // Variable reference
        if (variables.containsKey(expr)) {
            return variables.get(expr);
        }
        
        // Simple arithmetic
        if (expr.matches(".*[+\\-*/].*")) {
            return "[calculated: " + expr + "]";
        }
        
        return expr;
    }
    
    private Object getDefaultValue(String type) {
        switch (type) {
            case "int": case "long": return 0;
            case "double": case "float": return 0.0;
            case "boolean": return false;
            case "char": return '\u0000';
            default: return null;
        }
    }
    
    static class AnalysisResult {
        final String type;
        final String description;
        final int complexity;
        
        AnalysisResult(String type, String description, int complexity) {
            this.type = type;
            this.description = description;
            this.complexity = complexity;
        }
    }
    
    public Map<String, Object> getVariables() {
        return new HashMap<>(variables);
    }
}

class ExplanationGenerator {
    public String summarize(Map<Integer, CodeAnalyzer.AnalysisResult> analysis, Map<String, Object> variables) {
        Map<String, Long> typeCounts = analysis.values().stream()
            .collect(Collectors.groupingBy(r -> r.type, Collectors.counting()));
        
        int totalComplexity = analysis.values().stream().mapToInt(r -> r.complexity).sum();
        
        StringBuilder summary = new StringBuilder();
        summary.append("\n📊 Analysis Summary:\n");
        summary.append("Lines: ").append(analysis.size());
        summary.append(", Complexity: ").append(totalComplexity).append("\n");
        
        typeCounts.forEach((type, count) -> 
            summary.append("• ").append(type.toLowerCase()).append(": ").append(count).append("\n"));
        
        if (!variables.isEmpty()) {
            summary.append("\n🔧 Variables:\n");
            variables.forEach((k, v) -> summary.append("  ").append(k).append(" = ").append(v).append("\n"));
        }
        
        return summary.toString();
    }
}

class FlowChartGenerator {
    public void generate(Map<Integer, CodeAnalyzer.AnalysisResult> analysis) {
        System.out.println("\n🔄 Execution Flow:");
        analysis.forEach((line, result) -> {
            String icon = getIcon(result.type);
            System.out.printf("%s Line %d: %s\n", icon, line, result.description);
        });
    }
    
    private String getIcon(String type) {
        switch (type) {
            case "DECLARATION": return "📝";
            case "ASSIGNMENT": return "✏️";
            case "LOOP": return "🔄";
            case "CONDITION": return "❓";
            case "OUTPUT": return "📤";
            case "METHOD": return "⚙️";
            default: return "▶️";
        }
    }
}

public class DynamicCodeExplainer {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("🚀 Dynamic Code Explainer");
            System.out.println("Enter Java code (type 'END' to finish, 'HELP' for examples):");

            StringBuilder sb = new StringBuilder();
            String line;
            while(!(line = sc.nextLine()).equals("END")) {
                if (line.equals("HELP")) {
                    showExamples();
                    continue;
                }
                sb.append(line).append("\n");
            }
            
            if (sb.length() == 0) {
                System.out.println("❌ No code entered.");
                return;
            }

            CodeAnalyzer analyzer = new CodeAnalyzer(sb.toString());
            Map<Integer, CodeAnalyzer.AnalysisResult> analysis = analyzer.analyze();

            ExplanationGenerator explainer = new ExplanationGenerator();
            FlowChartGenerator flowGen = new FlowChartGenerator();

            System.out.println("\n⚡ Real-time Execution:");
            ExecutorService executor = Executors.newSingleThreadExecutor();
            
            for (Map.Entry<Integer, CodeAnalyzer.AnalysisResult> entry : analysis.entrySet()) {
                CodeAnalyzer.AnalysisResult result = entry.getValue();
                String icon = getExecutionIcon(result.type);
                
                System.out.printf("%s Executing Line %d: %s", icon, entry.getKey(), result.description);
                
                // Dynamic delay based on complexity
                int delay = result.complexity * 200;
                
                Future<?> task = executor.submit(() -> {
                    try {
                        Thread.sleep(delay);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
                
                try {
                    task.get(2, TimeUnit.SECONDS);
                    System.out.println(" ✅");
                } catch (Exception e) {
                    System.out.println(" ⏸️");
                    break;
                }
            }
            
            executor.shutdown();

            System.out.println(explainer.summarize(analysis, analyzer.getVariables()));
            flowGen.generate(analysis);

        } catch (IllegalArgumentException e) {
            System.out.println("❌ Invalid input: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("💥 Error: " + e.getMessage());
        }
    }
    
    private static String getExecutionIcon(String type) {
        switch (type) {
            case "DECLARATION": return "📝";
            case "ASSIGNMENT": return "✏️";
            case "LOOP": return "🔄";
            case "CONDITION": return "❓";
            case "OUTPUT": return "📤";
            case "METHOD": return "⚙️";
            default: return "▶️";
        }
    }
    
    private static void showExamples() {
        System.out.println("\n💡 Examples:");
        System.out.println("int x = 10;");
        System.out.println("String name = \"Java\";");
        System.out.println("if(x > 5) System.out.println(name);");
        System.out.println("for(int i = 0; i < 3; i++) System.out.println(i);");
        System.out.println();
    }
}
