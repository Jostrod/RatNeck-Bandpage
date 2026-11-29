

export default defineNuxtRouteMiddleware(async () => {

    const headers = useRequestHeaders(['cookie'])

    try {
    
            await $fetch('http://localhost:8080/api/auth/status', {
            method: 'GET',
            headers,
            credentials: 'include',
        })
        
   

    } catch {
          return navigateTo("/login")
       

    }
})

