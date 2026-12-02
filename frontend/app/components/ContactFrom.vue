<script setup lang="ts">
import { ref, reactive } from "vue";
import { FetchError } from "ofetch";

const successMessage = ref("");
const errorMessage = ref("");

const form = reactive({
  email: "",
  message: "",
});

const errors = reactive({
  email: "",
  message: "",
});

const validate = () => {
  ((errors.email = ""), (errors.message = ""));

  if (!form.email.trim()) {
    errors.email = "email address cannot be blank";
  }

  if (!form.message.trim()) {
    errors.message = "Cannot send a blank message";
  }

  return Object.values(errors).every((e) => !e);
};

async function handleSend() {
  errorMessage.value = "";
  successMessage.value = "";

  const isValid = validate();

  if (!isValid) {
    return;
  }
  try {
    const response = await $fetch("http://localhost:8080/api/contact", {
      method: "POST",
      headers: {
        "content-type": "application/json",
      },
      body: JSON.stringify({
        replyTo: form.email,
        message: form.message,
      }),
    });

    ((form.email = ""),
      (form.message = ""),
      (successMessage.value = "Email sent"));
  } catch (error) {
    if(error instanceof FetchError){
        console.error("Error:", error)
      if(error.statusCode === 400){
        errors.email = error.data.replyTo
        errors.message = error.data.message
      }
      else{
        errorMessage.value = error.data?.message || "Something went wrong"
      }
    
    }else{
  
      console.error("Error", error)
    }
  
  }

}
</script>

<template>
  <form
    class="flex flex-col items-center text-black font-bold"
    @submit.prevent="handleSend"
  >
    Email:
    <input
      type="email"
      placeholder="email@example.com"
      v-model="form.email"
      class="bg-gray-200 color-blue p-1"
    />

    <div v-if="errors.email">{{ errors.email }}</div>

    <br />

    Message:
    <textarea
      v-model="form.message"
      class="rounded-lg h-32 w-64 mb-3 bg-white p-1"
    ></textarea>

    <div v-if="errors.message">{{ errors.message }}</div>

    <BaseButton variant="primary">Send</BaseButton>

    <div v-if="successMessage">{{ successMessage }}</div>

    <div v-if="errorMessage">{{ errorMessage }}</div>
  </form>
</template>
