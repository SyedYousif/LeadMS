
<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { authService } from '../services/authService'

const router = useRouter()

// Selected user role
const userType = ref('branch')

// Form fields
const branchCode = ref('')
const userId = ref('')
const password = ref('')

const showPassword = ref(false)
const loading = ref(false)
const errorMessage = ref('')

// Role condition
const isBranchUser = computed(() => userType.value === 'branch')

// Change user role
function selectRole(role) {
  userType.value = role

  branchCode.value = ''
  userId.value = ''
  password.value = ''

  errorMessage.value = ''
}

// Login function

async function handleLogin() {
  errorMessage.value = ''

  if (isBranchUser.value && !branchCode.value.trim()) {
    errorMessage.value = 'Please enter Branch Code.'
    return
  }

  if (!userId.value.trim()) {
    errorMessage.value = 'Please enter User ID.'
    return
  }

  if (!password.value) {
    errorMessage.value = 'Please enter Password.'
    return
  }

  const credentials = {
    role: userType.value,
    ...(isBranchUser.value && {
      branchCode: branchCode.value.trim()
    }),
    userId: userId.value.trim(),
    password: password.value
  }

  loading.value = true

  try {
    const response = await authService.login(credentials)

    // Store demo user information for frontend testing
    sessionStorage.setItem(
      'currentUser',
      JSON.stringify(response.user)
    )

    sessionStorage.setItem(
      'authToken',
      response.token
    )

    if (response.role === 'branch') {
      router.push('/branch/dashboard')
    } else if (response.role === 'helpdesk') {
      router.push('/helpdesk/dashboard')
    }

  } catch (error) {
    errorMessage.value = error.message

  } finally {
    loading.value = false
  }
}

</script>

<template>
  <div class="login-page">

    <!-- LEFT SIDE -->
    <section class="hero-section">

      <div class="hero-overlay"></div>

      <div class="hero-content">

        <div class="hero-brand">
          <span class="brand-symbol">DS</span>
          <span>Dynamic <strong>Sales</strong></span>
        </div>

        <div class="hero-caption">
          <h1>Building Relationships.</h1>
          <h1>Creating Opportunities.</h1>

          <p>
            A centralized platform for managing customer
            relationships and business opportunities.
          </p>
        </div>

        <div class="hero-footer">
          BANK AL HABIB LIMITED
        </div>

      </div>
    </section>

    <!-- RIGHT SIDE -->
    <section class="login-section">

      <div class="login-container">

        <!-- BRANDING -->
        <div class="login-brand">

          <div class="ds-logo">DS</div>

          <div class="brand-name">
            <span>Dynamic</span>
            <strong>Sales</strong>
          </div>

        </div>

        <!-- WELCOME -->
        <div class="welcome-text">
          <h2>Welcome Back</h2>
          <p>Please select your user type and sign in.</p>
        </div>

        <!-- ROLE SELECTION -->
        <div class="role-selection">

          <button
            type="button"
            class="role-button"
            :class="{ active: userType === 'branch' }"
            @click="selectRole('branch')"
          >
            <span>▣</span>
            Branch User
          </button>

          <button
            type="button"
            class="role-button"
            :class="{ active: userType === 'helpdesk' }"
            @click="selectRole('helpdesk')"
          >
            <span>◉</span>
            Help Desk
          </button>

        </div>

        <!-- LOGIN FORM -->
        <form @submit.prevent="handleLogin">

          <!-- BRANCH CODE -->
          <div v-if="isBranchUser" class="form-group">

            <label for="branchCode">Branch Code</label>

            <div class="input-wrapper">
              <span class="input-icon">⌂</span>

              <input
                id="branchCode"
                v-model="branchCode"
                type="text"
                placeholder="Enter Branch Code"
                autocomplete="organization"
              />
            </div>

          </div>

          <!-- USER ID -->
          <div class="form-group">

            <label for="userId">User ID</label>

            <div class="input-wrapper">
              <span class="input-icon">♙</span>

              <input
                id="userId"
                v-model="userId"
                type="text"
                placeholder="Enter User ID"
                autocomplete="username"
              />
            </div>

          </div>

          <!-- PASSWORD -->
          <div class="form-group">

            <label for="password">Password</label>

            <div class="input-wrapper">

              <span class="input-icon">▣</span>

              <input
                id="password"
                v-model="password"
                :type="showPassword ? 'text' : 'password'"
                placeholder="Enter Password"
                autocomplete="current-password"
              />

              <button
                type="button"
                class="password-toggle"
                @click="showPassword = !showPassword"
              >
                {{ showPassword ? 'Hide' : 'Show' }}
              </button>

            </div>

          </div>

          <!-- ERROR MESSAGE -->
          <div v-if="errorMessage" class="error-message">
            {{ errorMessage }}
          </div>

          <!-- LOGIN BUTTON -->
          <button
            type="submit"
            class="login-button"
            :disabled="loading"
          >
            {{ loading ? 'Signing In...' : 'Sign In →' }}
          </button>

        </form>

        <!-- FOOTER -->
        <div class="login-footer">
          <p>Authorized Personnel Only</p>
          <p>© Bank AL Habib Limited</p>
        </div>

      </div>

    </section>

  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  background: #182638;
  font-family: 'Inter', sans-serif;
}

/* LEFT SECTION */

.hero-section {
  width: 65%;
  min-height: 100vh;
  position: relative;
  overflow: hidden;

  background:
    linear-gradient(
      90deg,
      rgba(8, 19, 34, 0.55),
      rgba(8, 19, 34, 0.08)
    ),
    url('/images/login-bg.jpg') center / cover no-repeat,
    linear-gradient(135deg, #526477, #172b40);
}

.hero-overlay {
  position: absolute;
  inset: 0;

  background: linear-gradient(
    0deg,
    rgba(5, 16, 30, 0.85),
    transparent 65%
  );
}

.hero-content {
  position: relative;
  z-index: 1;
  height: 100vh;
  padding: 55px 65px;

  display: flex;
  flex-direction: column;
  justify-content: space-between;

  color: white;
}

.hero-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 23px;
}

.brand-symbol {
  background: white;
  color: #142b48;
  padding: 9px;
  border-radius: 6px;
  font-weight: 800;
}

.hero-caption {
  margin-bottom: 55px;
}

.hero-caption h1 {
  font-size: clamp(25px, 3vw, 42px);
  line-height: 1.4;
}

.hero-caption p {
  margin-top: 17px;
  max-width: 450px;
  font-size: 14px;
  line-height: 1.8;
  color: #e2e8f0;
}

.hero-footer {
  font-size: 11px;
  letter-spacing: 2px;
  color: #d1d9e4;
}

/* RIGHT SECTION */

.login-section {
  width: 35%;
  min-width: 390px;
  min-height: 100vh;

  display: flex;
  align-items: center;
  justify-content: center;

  padding: 40px 35px;
  background: #182638;
  color: white;
}

.login-container {
  width: 100%;
  max-width: 390px;
}

.login-brand {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 12px;
  margin-bottom: 48px;
}

.ds-logo {
  background: white;
  color: #182638;
  font-size: 23px;
  font-weight: 800;
  padding: 10px;
  border-radius: 6px;
}

.brand-name {
  display: flex;
  flex-direction: column;
  font-size: 19px;
  line-height: 1.35;
}

.welcome-text {
  margin-bottom: 27px;
}

.welcome-text h2 {
  font-size: 25px;
  margin-bottom: 9px;
}

.welcome-text p {
  font-size: 12px;
  color: #aebdcd;
}

/* ROLE SELECTION */

.role-selection {
  display: flex;
  gap: 10px;
  margin-bottom: 28px;
}

.role-button {
  flex: 1;
  padding: 13px 8px;
  border: 1px solid #43556a;
  border-radius: 5px;
  background: transparent;
  color: #c5d0dc;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.role-button.active {
  background: #294b70;
  color: white;
  border-color: #4e8bc4;
}

/* INPUT FIELDS */

.form-group {
  margin-bottom: 21px;
}

.form-group label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: #d7e0e9;
  margin-bottom: 9px;
}

.input-wrapper {
  display: flex;
  align-items: center;
  height: 49px;
  border: 1px solid #43556a;
  border-radius: 5px;
  background: #202f42;
  padding: 0 13px;
}

.input-wrapper:focus-within {
  border-color: #65a5e2;
}

.input-icon {
  color: #9db2c9;
  margin-right: 11px;
}

.input-wrapper input {
  width: 100%;
  border: none;
  outline: none;
  background: transparent;
  color: white;
  font-size: 12px;
}

.input-wrapper input::placeholder {
  color: #8999aa;
}

.password-toggle {
  border: none;
  background: transparent;
  color: #8db8e2;
  font-size: 11px;
  cursor: pointer;
}

/* LOGIN BUTTON */

.login-button {
  width: 100%;
  height: 48px;
  border: none;
  border-radius: 5px;
  margin-top: 9px;
  background: white;
  color: #172c45;
  font-size: 13px;
  font-weight: 700;
  cursor: pointer;
}

.login-button:hover {
  background: #dceafa;
}

.login-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* MESSAGES */

.error-message {
  color: #ffb5b5;
  background: rgba(220, 50, 50, 0.13);
  padding: 11px;
  border-radius: 5px;
  margin-bottom: 15px;
  font-size: 11px;
}

/* FOOTER */

.login-footer {
  margin-top: 40px;
  text-align: center;
  color: #8799ac;
  font-size: 10px;
  line-height: 2;
}

/* RESPONSIVE */

@media (max-width: 850px) {
  .hero-section {
    display: none;
  }

  .login-section {
    width: 100%;
    min-width: 0;
    padding: 35px 24px;
  }

  .login-container {
    max-width: 420px;
  }
}
</style>
