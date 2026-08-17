package fr.ediciones_eni.jakartaee.jpa.utils;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Interceptor @Transactional
public class TransactionalInterceptor 
{
	private @Inject EntityManager em;
 
	@AroundInvoke
	public Object invoke(InvocationContext context) throws Exception
	{
		Object resultado=null;
		System.out.println("INICIO TRANSACCION");
		EntityTransaction t = em.getTransaction();
		try 
		{
			if(!t.isActive())
			{
				t.begin();
			}
			resultado = context.proceed();
			if(t != null && t.isActive())
			{
				t.commit();
			}
			return resultado;
		} 
		catch(Exception e) 
		{
			System.out.println("ERROR");
			e.printStackTrace();
			t.rollback();
			throw e;
		} 
	}	 
}
