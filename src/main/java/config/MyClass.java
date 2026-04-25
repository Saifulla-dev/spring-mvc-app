package config;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


public class MyClass extends AbstractAnnotationConfigDispatcherServletInitializer{

		@Override
		protected Class<?> @Nullable [] getRootConfigClasses() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		protected Class<?> @Nullable [] getServletConfigClasses() {
			// TODO Auto-generated method stub
			Class [] a = {SpringConfig.class};
			return a;
		}

		@Override
		protected String[] getServletMappings() {
			// TODO Auto-generated method stub
			String [] a = {"/"};
			return a;
		}

	}

