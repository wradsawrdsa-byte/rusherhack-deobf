import com.sun.tools.attach.VirtualMachine;

/** Attach StrAgent to a running Minecraft JVM. */
public final class AgentAttach {

    public static void main(String[] args) throws Exception {
        String pid = args[0];
        String jar = args[1];
        String props = args.length > 2 ? args[2] : "";
        VirtualMachine vm = VirtualMachine.attach(pid);
        try {
            vm.loadAgent(jar, props);
            System.out.println("attached to " + pid + " with " + jar);
        } finally {
            vm.detach();
        }
    }

    private AgentAttach() {
    }
}
