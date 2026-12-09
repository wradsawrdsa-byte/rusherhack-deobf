package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import org.rusherhack.local.LocalAccess;

@SuppressFBWarnings({"RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE"})
final class NativeLibraryLoader implements Closeable {
   private static final String PROP_LIBRARY_DISABLE = "org.newsclub.net.unix.library.disable";
   private static final String PROP_LIBRARY_OVERRIDE = "org.newsclub.net.unix.library.override";
   private static final String PROP_LIBRARY_OVERRIDE_FORCE = "org.newsclub.net.unix.library.override.force";
   private static final String PROP_LIBRARY_TMPDIR = "org.newsclub.net.unix.library.tmpdir";
   private static final File TEMP_DIR;
   private static final List<String> ARCHITECTURE_AND_OS = architectureAndOS();
   private static final String LIBRARY_NAME = "junixsocket-native";
   private static final AtomicBoolean LOADED = new AtomicBoolean(false);

   static File tempDir() {
      return TEMP_DIR;
   }

   private List<NativeLibraryLoader.LibraryCandidate> tryProviderClass(String providerClassname, String artifactName) throws IOException, ClassNotFoundException {
      Class<?> providerClass = Class.forName(providerClassname);
      String version = getArtifactVersion(providerClass, artifactName);
      String libraryNameAndVersion = "junixsocket-native-" + version;
      return this.findLibraryCandidates(artifactName, libraryNameAndVersion, providerClass);
   }

   public static String getJunixsocketVersion() throws IOException {
      String v = BuildProperties.getBuildProperties().get("git.build.version");
      return v != null && !v.startsWith("$") ? v : getArtifactVersion(AFSocket.class, "junixsocket-common");
   }

   private static String getArtifactVersion(Class<?> providerClass, String... artifactNames) throws IOException {
      int var3 = artifactNames.length;
      byte var4 = 0;
      if (var4 < var3) {
         String artifactName = artifactNames[var4];
         Properties p = new Properties();
         String resource = "/META-INF/maven/com.kohlschutter.junixsocket/" + artifactName + "/pom.properties";
         InputStream in = providerClass.getResourceAsStream(resource);

         String var10;
         try {
            if (in == null) {
               throw new FileNotFoundException("Could not find resource " + resource + " relative to " + providerClass);
            }

            p.load(in);
            String version = p.getProperty("version");
            Objects.requireNonNull(version, "Could not read version from pom.properties");
            var10 = version;
         } catch (Throwable var12) {
            if (in != null) {
               try {
                  in.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (in != null) {
            in.close();
         }

         return var10;
      } else {
         throw new IllegalStateException("No artifact names specified");
      }
   }

   private synchronized void setLoaded(String library) {
      setLoaded0(library);
   }

   @SuppressFBWarnings({"THROWS_METHOD_THROWS_RUNTIMEEXCEPTION"})
   private static synchronized void setLoaded0(String library) {
      if (LOADED.compareAndSet(false, true)) {
         NativeUnixSocket.setLoaded(true);
         AFSocket.loadedLibrary = library;

         try {
            NativeUnixSocket.init();
         } catch (RuntimeException var2) {
            throw var2;
         } catch (Exception var3) {
            throw new IllegalStateException(var3);
         }
      }
   }

   private Throwable loadLibraryOverride() {
      String libraryOverride = System.getProperty("org.newsclub.net.unix.library.override", "");
      String libraryOverrideForce = System.getProperty("org.newsclub.net.unix.library.override.force", "false");
      if (libraryOverride.isEmpty() && libraryOverrideForce.startsWith("/")) {
         libraryOverride = libraryOverrideForce;
         libraryOverrideForce = "true";
      }

      if (!libraryOverride.isEmpty()) {
         try {
            System.load(libraryOverride);
            this.setLoaded(libraryOverride);
            return null;
         } catch (LinkageError | Exception var4) {
            if (Boolean.parseBoolean(libraryOverrideForce)) {
               throw var4;
            } else {
               return var4;
            }
         }
      } else {
         return new Exception("No library specified with -Dorg.newsclub.net.unix.library.override=");
      }
   }

   private static Object loadLibrarySyncMonitor() {
      Object monitor = NativeLibraryLoader.class.getClassLoader();
      return monitor == null ? NativeLibraryLoader.class : monitor;
   }

   public synchronized void loadLibrary() {
      synchronized (loadLibrarySyncMonitor()) {
         if (!LOADED.get()) {
            NativeUnixSocket.initPre();
            if ("provided".equals(System.getProperty("org.newsclub.net.unix.library.override.force", ""))) {
               this.setLoaded("provided");
            } else {
               boolean provided = false;

               try {
                  NativeUnixSocket.noop();
                  provided = true;
               } catch (Exception | UnsatisfiedLinkError var11) {
               }

               if (provided) {
                  this.setLoaded("provided");
               } else if (Boolean.parseBoolean(System.getProperty("org.newsclub.net.unix.library.disable", "false"))) {
                  throw this.initCantLoadLibraryError(
                     Collections.singletonList(
                        new UnsupportedOperationException("junixsocket disabled by System.property org.newsclub.net.unix.library.disable")
                     )
                  );
               } else {
                  List<Throwable> suppressedThrowables = new ArrayList<>();
                  Throwable ex = this.loadLibraryOverride();
                  if (ex != null) {
                     suppressedThrowables.add(ex);
                     List<NativeLibraryLoader.LibraryCandidate> candidates = this.initLibraryCandidates(suppressedThrowables);
                     String loadedLibraryId = null;

                     for (NativeLibraryLoader.LibraryCandidate candidate : candidates) {
                        try {
                           if ((loadedLibraryId = candidate.load()) != null) {
                              break;
                           }
                        } catch (LinkageError | Exception var12) {
                           suppressedThrowables.add(var12);
                        }
                     }

                     for (NativeLibraryLoader.LibraryCandidate candidate : candidates) {
                        candidate.close();
                     }

                     if (loadedLibraryId == null) {
                        throw this.initCantLoadLibraryError(suppressedThrowables);
                     } else {
                        this.setLoaded(loadedLibraryId);
                     }
                  }
               }
            }
         }
      }
   }

   private UnsatisfiedLinkError initCantLoadLibraryError(List<Throwable> suppressedThrowables) {
      String message = "Could not load native library junixsocket-native for architecture " + ARCHITECTURE_AND_OS;
      String cp = System.getProperty("java.class.path", "");
      if (cp.contains("junixsocket-native-custom/target-eclipse") || cp.contains("junixsocket-native-common/target-eclipse")) {
         message = message
            + "\n\n*** ECLIPSE USERS ***\nIf you're running from within Eclipse, please close the projects \"junixsocket-native-common\" and \"junixsocket-native-custom\"\n";
      }

      UnsatisfiedLinkError e = new UnsatisfiedLinkError(message);
      if (suppressedThrowables != null) {
         for (Throwable suppressed : suppressedThrowables) {
            e.addSuppressed(suppressed);
         }
      }

      throw e;
   }

   private List<NativeLibraryLoader.LibraryCandidate> initLibraryCandidates(List<Throwable> suppressedThrowables) {
      List<NativeLibraryLoader.LibraryCandidate> candidates = new ArrayList<>();

      try {
         String version = getArtifactVersion(this.getClass(), "junixsocket-common", "junixsocket-core");
         if (version != null) {
            candidates.add(new NativeLibraryLoader.StandardLibraryCandidate(version));
         }
      } catch (Exception var6) {
         suppressedThrowables.add(var6);
      }

      try {
         candidates.addAll(this.tryProviderClass("org.newsclub.lib.junixsocket.custom.NarMetadata", "junixsocket-native-custom"));
      } catch (Exception var5) {
         suppressedThrowables.add(var5);
      }

      try {
         candidates.addAll(this.tryProviderClass("org.newsclub.lib.junixsocket.common.NarMetadata", "junixsocket-native-common"));
      } catch (Exception var4) {
         suppressedThrowables.add(var4);
      }

      candidates.add(new NativeLibraryLoader.StandardLibraryCandidate(null));
      return candidates;
   }

   private static String lookupArchProperty(String key, String defaultVal) {
      return System.getProperty(key, defaultVal).replaceAll("[ /\\\\'\";:\\$]", "");
   }

   private static List<String> architectureAndOS() {
      String arch = lookupArchProperty("os.arch", "UnknownArch");
      String osName = lookupArchProperty("os.name", "UnknownOS");
      String vmName = lookupArchProperty("java.vm.name", "UnknownVM");
      String vmSpecVendor = lookupArchProperty("java.vm.specification.vendor", "UnknownSpecificationVendor");
      List<String> list = new ArrayList<>();
      if ("Dalvik".equals(vmName) || vmSpecVendor.contains("Android")) {
         list.add(arch + "-Android");
      }

      list.add(arch + "-" + osName);
      if (osName.startsWith("Windows") && !"Windows10".equals(osName)) {
         list.add(arch + "-Windows10");
      }

      return list;
   }

   static List<String> getArchitectureAndOS() {
      return ARCHITECTURE_AND_OS;
   }

   private static URL validateResourceURL(URL url) {
      if (url == null) {
         return null;
      } else {
         try {
            InputStream in = LocalAccess.openStream(url);

            URL var2;
            try {
               var2 = url;
            } catch (Throwable var5) {
               if (in != null) {
                  try {
                     in.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (in != null) {
               in.close();
            }

            return var2;
         } catch (IOException var6) {
            return null;
         }
      }
   }

   private List<NativeLibraryLoader.LibraryCandidate> findLibraryCandidates(String artifactName, String libraryNameAndVersion, Class<?> providerClass) {
      String mappedName = System.mapLibraryName(libraryNameAndVersion);
      String[] prefixes = mappedName.startsWith("lib") ? new String[]{""} : new String[]{"", "lib"};
      List<NativeLibraryLoader.LibraryCandidate> list = new ArrayList<>();

      for (String archOs : ARCHITECTURE_AND_OS) {
         for (String compiler : new String[]{"clang", "gcc"}) {
            for (String prefix : prefixes) {
               String path = "/lib/" + archOs + "-" + compiler + "/jni/" + prefix + mappedName;
               URL url = validateResourceURL(providerClass.getResource(path));
               if (url != null) {
                  list.add(new NativeLibraryLoader.ClasspathLibraryCandidate(artifactName, libraryNameAndVersion, path, url));
               }

               String nodepsPath = this.nodepsPath(path);
               if (nodepsPath != null) {
                  url = validateResourceURL(providerClass.getResource(nodepsPath));
                  if (url != null) {
                     list.add(new NativeLibraryLoader.ClasspathLibraryCandidate(artifactName, libraryNameAndVersion, nodepsPath, url));
                  }
               }
            }
         }
      }

      return list;
   }

   private String nodepsPath(String path) {
      int lastDot = path.lastIndexOf(46);
      return lastDot == -1 ? null : path.substring(0, lastDot) + ".nodeps" + path.substring(lastDot);
   }

   @Override
   public void close() {
   }

   static {
      String dir = System.getProperty("org.newsclub.net.unix.library.tmpdir", null);
      TEMP_DIR = dir == null ? null : new File(dir);
   }

   private static final class ClasspathLibraryCandidate extends NativeLibraryLoader.LibraryCandidate {
      private final String artifactName;
      private final URL library;
      private final String path;

      ClasspathLibraryCandidate(String artifactName, String libraryNameAndVersion, String path, URL library) {
         super(libraryNameAndVersion);
         this.artifactName = artifactName;
         this.path = path;
         this.library = library;
      }

      @Override
      synchronized String load() throws IOException, LinkageError {
         if (this.libraryNameAndVersion == null) {
            return null;
         } else {
            File libDir = NativeLibraryLoader.TEMP_DIR;

            for (int attempt = 0; attempt < 3; attempt++) {
               File libFile;
               try {
                  libFile = File.createTempFile("libtmp", System.mapLibraryName(this.libraryNameAndVersion), libDir);
                  InputStream libraryIn = LocalAccess.openStream(this.library);

                  try {
                     OutputStream out = new FileOutputStream(libFile);

                     try {
                        byte[] buf = new byte[4096];

                        int read;
                        while ((read = libraryIn.read(buf)) >= 0) {
                           out.write(buf, 0, read);
                        }
                     } catch (Throwable var20) {
                        try {
                           out.close();
                        } catch (Throwable var17) {
                           var20.addSuppressed(var17);
                        }

                        throw var20;
                     }

                     out.close();
                  } catch (Throwable var21) {
                     if (libraryIn != null) {
                        try {
                           libraryIn.close();
                        } catch (Throwable var16) {
                           var21.addSuppressed(var16);
                        }
                     }

                     throw var21;
                  }

                  if (libraryIn != null) {
                     libraryIn.close();
                  }
               } catch (IOException var22) {
                  throw var22;
               }

               try {
                  System.load(libFile.getAbsolutePath());
                  break;
               } catch (UnsatisfiedLinkError var18) {
                  String message = var18.getMessage().toLowerCase(Locale.getDefault());
                  if (!message.contains("perm")) {
                     throw var18;
                  }

                  switch (attempt) {
                     case 0:
                        libDir = new File(System.getProperty("user.home", "."));
                        break;
                     case 1:
                        libDir = new File(System.getProperty("user.dir", "."));
                        break;
                     default:
                        throw var18;
                  }
               } finally {
                  if (!libFile.delete()) {
                     libFile.deleteOnExit();
                  }
               }
            }

            return this.artifactName + "/" + this.libraryNameAndVersion;
         }
      }

      @Override
      public void close() {
      }

      @Override
      public String toString() {
         return super.toString() + "(" + this.artifactName + ":" + this.path + ")";
      }
   }

   private abstract static class LibraryCandidate implements Closeable {
      protected final String libraryNameAndVersion;

      protected LibraryCandidate(String libraryNameAndVersion) {
         this.libraryNameAndVersion = libraryNameAndVersion;
      }

      @SuppressFBWarnings({"THROWS_METHOD_THROWS_CLAUSE_BASIC_EXCEPTION"})
      abstract String load() throws Exception;

      @Override
      public abstract void close();

      @Override
      public String toString() {
         return super.toString() + "[" + this.libraryNameAndVersion + "]";
      }
   }

   private static final class StandardLibraryCandidate extends NativeLibraryLoader.LibraryCandidate {
      StandardLibraryCandidate(String version) {
         super(version == null ? "junixsocket-native" : "junixsocket-native-" + version);
      }

      @SuppressFBWarnings({"THROWS_METHOD_THROWS_CLAUSE_BASIC_EXCEPTION"})
      @Override
      String load() throws Exception, LinkageError {
         if (this.libraryNameAndVersion != null) {
            System.loadLibrary(this.libraryNameAndVersion);
            return this.libraryNameAndVersion;
         } else {
            return null;
         }
      }

      @Override
      public void close() {
      }

      @Override
      public String toString() {
         return super.toString() + "(standard library path)";
      }
   }
}
