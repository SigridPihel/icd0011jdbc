package proxy;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListProvider {

    private static Logger logger = LogManager.getLogger(ListProvider.class);

    public MyList getList() {

        logger.debug("ListProvider.getList() called");

        MyList realObject = new MyListImpl();  // reaalne objekt, mis teeb tegelikult asju

        MyList proxy = (MyList) Proxy.newProxyInstance(  // Proxy.newProxyInstance teeb proxy, mis votab kaasa 3 argumenti
                Thread.currentThread().getContextClassLoader(),  // iga klassi laeb sisse mingi classloader, neid on erinevaid, voimalik ise ka kirj, teeme klassi dynaamilsielt
                new Class[] { MyList.class },  // genereerime dynaamilselt ehk kaigu pealt uue klassi, see peab vastama MyList liidesele
                new DynamicInvocationHandler(realObject));  // kirjas kaitumine, mis ss juhtub, kui keegi selle objekti poole poordub

        return proxy;
    }

    private static class DynamicInvocationHandler implements InvocationHandler {

        private MyList realObject;

        public DynamicInvocationHandler(MyList realObject) {
            this.realObject = realObject;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws InvocationTargetException, IllegalAccessException {

            var stream = args == null
                    ? Stream.empty()
                    : Arrays.stream(args);


            String argString = stream
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));


            logger.debug("%s(%s)".formatted(
                    method.getName(), argString));

            // this will be called for every method that is invoked on the proxy


            // delegate to underlying object
             return method.invoke(realObject, args);

//            return null;
        }
    }
}
