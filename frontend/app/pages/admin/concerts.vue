<script setup lang="ts">

definePageMeta({ 
    middleware: 'auth'
 })

</script>


<template>
    <AdminConcertForm />
    <AdminLogOutButton />
</template>